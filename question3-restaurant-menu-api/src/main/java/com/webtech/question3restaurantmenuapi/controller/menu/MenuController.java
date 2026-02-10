package com.webtech.question3restaurantmenuapi.controller.menu;

import com.webtech.question3restaurantmenuapi.model.menu.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

	private final List<MenuItem> menu = new ArrayList<>(
			List.of(
					new MenuItem(1L, "Bruschetta", "Grilled bread with tomato and basil", 5.99, "Appetizer", true),
					new MenuItem(2L, "Chicken Wings", "Spicy wings with dip", 7.49, "Appetizer", true),
					new MenuItem(3L, "Margherita Pizza", "Tomato, mozzarella, basil", 11.99, "Main Course", true),
					new MenuItem(4L, "Beef Burger", "Beef patty, cheese, fries", 12.49, "Main Course", false),
					new MenuItem(5L, "Caesar Salad", "Romaine, parmesan, croutons", 8.25, "Main Course", true),
					new MenuItem(6L, "Chocolate Cake", "Rich chocolate slice", 4.75, "Dessert", true),
					new MenuItem(7L, "Ice Cream", "Vanilla scoop", 3.50, "Dessert", false),
					new MenuItem(8L, "Lemonade", "Fresh lemonade", 2.99, "Beverage", true)
			)
	);

	@GetMapping
	public ResponseEntity<List<MenuItem>> getAllMenuItems() {
		return ResponseEntity.ok(menu);
	}

	@GetMapping("/{id}")
	public ResponseEntity<MenuItem> getMenuItem(@PathVariable Long id) {
		return findById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/category/{category}")
	public ResponseEntity<List<MenuItem>> getByCategory(@PathVariable String category) {
		String c = category == null ? "" : category.trim().toLowerCase();
		List<MenuItem> result = menu.stream()
				.filter(i -> i.getCategory() != null && i.getCategory().toLowerCase().equals(c))
				.toList();
		return ResponseEntity.ok(result);
	}

	@GetMapping("/available")
	public ResponseEntity<List<MenuItem>> getByAvailability(@RequestParam(name = "available", defaultValue = "true") boolean available) {
		List<MenuItem> result = menu.stream()
				.filter(i -> i.isAvailable() == available)
				.toList();
		return ResponseEntity.ok(result);
	}

	@GetMapping("/search")
	public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
		String q = name == null ? "" : name.trim().toLowerCase();
		List<MenuItem> result = menu.stream()
				.filter(i -> i.getName() != null && i.getName().toLowerCase().contains(q))
				.toList();
		return ResponseEntity.ok(result);
	}

	@PostMapping
	public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
		if (item.getId() == null) {
			item.setId(nextId());
		}
		menu.add(item);
		return ResponseEntity.status(HttpStatus.CREATED).body(item);
	}

	@PutMapping("/{id}/availability")
	public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
		Optional<MenuItem> existingOpt = findById(id);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		MenuItem existing = existingOpt.get();
		existing.setAvailable(!existing.isAvailable());
		return ResponseEntity.ok(existing);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
		Optional<MenuItem> existingOpt = findById(id);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		menu.remove(existingOpt.get());
		return ResponseEntity.noContent().build();
	}

	private Optional<MenuItem> findById(Long id) {
		return menu.stream().filter(i -> i.getId() != null && i.getId().equals(id)).findFirst();
	}

	private long nextId() {
		return menu.stream()
				.map(MenuItem::getId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}
}


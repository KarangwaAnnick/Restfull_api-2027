package com.webtech.question4ecommerceproductapi.controller.ecommerce;

import com.webtech.question4ecommerceproductapi.model.ecommerce.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final List<Product> products = new ArrayList<>(
			List.of(
					new Product(1L, "Wireless Mouse", "Ergonomic wireless mouse", 19.99, "Electronics", 25, "LogiTech"),
					new Product(2L, "Mechanical Keyboard", "Blue switches keyboard", 59.99, "Electronics", 10, "KeyPro"),
					new Product(3L, "Running Shoes", "Lightweight running shoes", 79.50, "Sports", 0, "FastStep"),
					new Product(4L, "Water Bottle", "Insulated stainless steel bottle", 14.25, "Sports", 60, "HydroMax"),
					new Product(5L, "Notebook", "A5 ruled notebook", 3.99, "Stationery", 120, "PaperCo"),
					new Product(6L, "Pen Set", "Ballpoint pen set (5 pcs)", 6.49, "Stationery", 40, "InkWorks"),
					new Product(7L, "Coffee Maker", "Drip coffee maker 1.5L", 49.00, "Home", 7, "HomeBrew"),
					new Product(8L, "LED Desk Lamp", "Dimmable desk lamp", 22.75, "Home", 15, "BrightLite"),
					new Product(9L, "Smartwatch", "Fitness tracking smartwatch", 129.99, "Electronics", 5, "Pulse"),
					new Product(10L, "Backpack", "Laptop backpack 15-inch", 34.95, "Fashion", 18, "UrbanCarry")
			)
	);

	@GetMapping
	public ResponseEntity<List<Product>> getAllProducts(
			@RequestParam(name = "page", required = false) Integer page,
			@RequestParam(name = "limit", required = false) Integer limit
	) {
		List<Product> all = new ArrayList<>(products);
		all.sort(Comparator.comparing(Product::getProductId, Comparator.nullsLast(Long::compareTo)));

		if (page == null || limit == null) {
			return ResponseEntity.ok(all);
		}
		if (page < 1 || limit < 1) {
			return ResponseEntity.ok(List.of());
		}

		int start = (page - 1) * limit;
		if (start >= all.size()) {
			return ResponseEntity.ok(List.of());
		}
		int end = Math.min(start + limit, all.size());
		return ResponseEntity.ok(all.subList(start, end));
	}

	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProduct(@PathVariable Long productId) {
		return findById(productId)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/category/{category}")
	public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
		String c = norm(category);
		return ResponseEntity.ok(products.stream()
				.filter(p -> norm(p.getCategory()).equals(c))
				.toList());
	}

	@GetMapping("/brand/{brand}")
	public ResponseEntity<List<Product>> getByBrand(@PathVariable String brand) {
		String b = norm(brand);
		return ResponseEntity.ok(products.stream()
				.filter(p -> norm(p.getBrand()).equals(b))
				.toList());
	}

	@GetMapping("/search")
	public ResponseEntity<List<Product>> search(@RequestParam("keyword") String keyword) {
		String q = norm(keyword);
		return ResponseEntity.ok(products.stream()
				.filter(p -> norm(p.getName()).contains(q) || norm(p.getDescription()).contains(q))
				.toList());
	}

	@GetMapping("/price-range")
	public ResponseEntity<List<Product>> priceRange(@RequestParam("min") Double min, @RequestParam("max") Double max) {
		double lo = min == null ? Double.NEGATIVE_INFINITY : min;
		double hi = max == null ? Double.POSITIVE_INFINITY : max;
		return ResponseEntity.ok(products.stream()
				.filter(p -> p.getPrice() != null && p.getPrice() >= lo && p.getPrice() <= hi)
				.toList());
	}

	@GetMapping("/in-stock")
	public ResponseEntity<List<Product>> inStock() {
		return ResponseEntity.ok(products.stream()
				.filter(p -> p.getStockQuantity() > 0)
				.toList());
	}

	@PostMapping
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
		if (product.getProductId() == null) {
			product.setProductId(nextId());
		}
		products.add(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(product);
	}

	@PutMapping("/{productId}")
	public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product updated) {
		Optional<Product> existingOpt = findById(productId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		Product existing = existingOpt.get();
		existing.setName(updated.getName());
		existing.setDescription(updated.getDescription());
		existing.setPrice(updated.getPrice());
		existing.setCategory(updated.getCategory());
		existing.setStockQuantity(updated.getStockQuantity());
		existing.setBrand(updated.getBrand());
		return ResponseEntity.ok(existing);
	}

	@PatchMapping("/{productId}/stock")
	public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam("quantity") int quantity) {
		Optional<Product> existingOpt = findById(productId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		Product existing = existingOpt.get();
		existing.setStockQuantity(quantity);
		return ResponseEntity.ok(existing);
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
		Optional<Product> existingOpt = findById(productId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		products.remove(existingOpt.get());
		return ResponseEntity.noContent().build();
	}

	private Optional<Product> findById(Long id) {
		return products.stream().filter(p -> p.getProductId() != null && p.getProductId().equals(id)).findFirst();
	}

	private long nextId() {
		return products.stream()
				.map(Product::getProductId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}

	private static String norm(String s) {
		return s == null ? "" : s.trim().toLowerCase();
	}
}


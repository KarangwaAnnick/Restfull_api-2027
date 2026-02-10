package com.webtech.question1libraryapi.controller.library;

import com.webtech.question1libraryapi.model.library.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

	private final List<Book> books = new ArrayList<>(
			List.of(
					new Book(1L, "Clean Code", "Robert Martin", "978-0132350884", 2008),
					new Book(2L, "Effective Java", "Joshua Bloch", "978-0134685991", 2018),
					new Book(3L, "Spring in Action", "Craig Walls", "978-1617294945", 2018)
			)
	);

	@GetMapping
	public ResponseEntity<List<Book>> getAllBooks() {
		return ResponseEntity.ok(books);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id) {
		return findById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/search")
	public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
		String q = title == null ? "" : title.trim().toLowerCase();
		List<Book> result = books.stream()
				.filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(q))
				.toList();
		return ResponseEntity.ok(result);
	}

	@PostMapping
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		if (book.getId() == null) {
			book.setId(nextId());
		}
		books.add(book);
		return ResponseEntity.status(HttpStatus.CREATED).body(book);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
		Optional<Book> existing = findById(id);
		if (existing.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		books.remove(existing.get());
		return ResponseEntity.noContent().build();
	}

	private Optional<Book> findById(Long id) {
		return books.stream().filter(b -> b.getId() != null && b.getId().equals(id)).findFirst();
	}

	private long nextId() {
		return books.stream()
				.map(Book::getId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}
}


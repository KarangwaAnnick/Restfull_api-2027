package com.webtech.bonususerprofileapi.controller.userprofile;

import com.webtech.bonususerprofileapi.model.userprofile.ApiResponse;
import com.webtech.bonususerprofileapi.model.userprofile.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

	private final List<UserProfile> users = new ArrayList<>(
			List.of(
					new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 25, "USA", "Hello world", true),
					new UserProfile(2L, "sara_ali", "sara@example.com", "Sara Ali", 22, "UAE", "CS student", true),
					new UserProfile(3L, "mohamed_n", "mohamed@example.com", "Mohamed Nour", 30, "Egypt", "Backend dev", false),
					new UserProfile(4L, "lina_s", "lina@example.com", "Lina Said", 19, "Jordan", "New here", true)
			)
	);

	@GetMapping
	public ResponseEntity<ApiResponse<List<UserProfile>>> getAll() {
		return ResponseEntity.ok(new ApiResponse<>(true, "Users fetched successfully", users));
	}

	@GetMapping("/{userId}")
	public ResponseEntity<ApiResponse<UserProfile>> getById(@PathVariable Long userId) {
		Optional<UserProfile> existing = findById(userId);
		if (existing.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "User profile not found", null));
		}
		return ResponseEntity.ok(new ApiResponse<>(true, "User fetched successfully", existing.get()));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<UserProfile>> create(@RequestBody UserProfile user) {
		if (user.getUserId() == null) {
			user.setUserId(nextId());
		}
		users.add(user);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>(true, "User profile created successfully", user));
	}

	@PutMapping("/{userId}")
	public ResponseEntity<ApiResponse<UserProfile>> update(@PathVariable Long userId, @RequestBody UserProfile updated) {
		Optional<UserProfile> existingOpt = findById(userId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "User profile not found", null));
		}

		UserProfile existing = existingOpt.get();
		existing.setUsername(updated.getUsername());
		existing.setEmail(updated.getEmail());
		existing.setFullName(updated.getFullName());
		existing.setAge(updated.getAge());
		existing.setCountry(updated.getCountry());
		existing.setBio(updated.getBio());
		existing.setActive(updated.isActive());

		return ResponseEntity.ok(new ApiResponse<>(true, "User profile updated successfully", existing));
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long userId) {
		Optional<UserProfile> existingOpt = findById(userId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "User profile not found", null));
		}
		users.remove(existingOpt.get());
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.body(new ApiResponse<>(true, "User profile deleted successfully", null));
	}

	@GetMapping("/search")
	public ResponseEntity<ApiResponse<List<UserProfile>>> search(
			@RequestParam(name = "username", required = false) String username,
			@RequestParam(name = "country", required = false) String country,
			@RequestParam(name = "minAge", required = false) Integer minAge,
			@RequestParam(name = "maxAge", required = false) Integer maxAge
	) {
		String u = norm(username);
		String c = norm(country);
		int min = minAge == null ? Integer.MIN_VALUE : minAge;
		int max = maxAge == null ? Integer.MAX_VALUE : maxAge;

		List<UserProfile> result = users.stream()
				.filter(p -> u.isEmpty() || norm(p.getUsername()).contains(u))
				.filter(p -> c.isEmpty() || norm(p.getCountry()).equals(c))
				.filter(p -> p.getAge() >= min && p.getAge() <= max)
				.toList();

		return ResponseEntity.ok(new ApiResponse<>(true, "Search completed successfully", result));
	}

	@PatchMapping("/{userId}/activate")
	public ResponseEntity<ApiResponse<UserProfile>> setActive(
			@PathVariable Long userId,
			@RequestParam(name = "active", defaultValue = "true") boolean active
	) {
		Optional<UserProfile> existingOpt = findById(userId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "User profile not found", null));
		}
		UserProfile existing = existingOpt.get();
		existing.setActive(active);
		String msg = active ? "User profile activated successfully" : "User profile deactivated successfully";
		return ResponseEntity.ok(new ApiResponse<>(true, msg, existing));
	}

	private Optional<UserProfile> findById(Long id) {
		return users.stream().filter(u -> u.getUserId() != null && u.getUserId().equals(id)).findFirst();
	}

	private long nextId() {
		return users.stream()
				.map(UserProfile::getUserId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}

	private static String norm(String s) {
		return s == null ? "" : s.trim().toLowerCase();
	}
}


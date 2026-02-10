package com.webtech.question5taskmanagementapi.controller.task;

import com.webtech.question5taskmanagementapi.model.task.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final List<Task> tasks = new ArrayList<>(
			List.of(
					new Task(1L, "Finish REST assignment", "Complete all required endpoints", false, "HIGH", "2026-02-15"),
					new Task(2L, "Read Spring notes", "Review controllers and mappings", true, "MEDIUM", "2026-02-10"),
					new Task(3L, "Buy groceries", "Milk, eggs, bread", false, "LOW", "2026-02-11"),
					new Task(4L, "Workout", "30 minutes cardio", false, "MEDIUM", "2026-02-12"),
					new Task(5L, "Update CV", "Add latest projects", true, "LOW", "2026-02-09")
			)
	);

	@GetMapping
	public ResponseEntity<List<Task>> getAllTasks() {
		return ResponseEntity.ok(tasks);
	}

	@GetMapping("/{taskId}")
	public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
		return findById(taskId)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/status")
	public ResponseEntity<List<Task>> getByCompletionStatus(@RequestParam("completed") boolean completed) {
		return ResponseEntity.ok(tasks.stream()
				.filter(t -> t.isCompleted() == completed)
				.toList());
	}

	@GetMapping("/priority/{priority}")
	public ResponseEntity<List<Task>> getByPriority(@PathVariable String priority) {
		String p = norm(priority);
		return ResponseEntity.ok(tasks.stream()
				.filter(t -> norm(t.getPriority()).equals(p))
				.toList());
	}

	@PostMapping
	public ResponseEntity<Task> createTask(@RequestBody Task task) {
		if (task.getTaskId() == null) {
			task.setTaskId(nextId());
		}
		tasks.add(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(task);
	}

	@PutMapping("/{taskId}")
	public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task updated) {
		Optional<Task> existingOpt = findById(taskId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		Task existing = existingOpt.get();
		existing.setTitle(updated.getTitle());
		existing.setDescription(updated.getDescription());
		existing.setCompleted(updated.isCompleted());
		existing.setPriority(updated.getPriority());
		existing.setDueDate(updated.getDueDate());
		return ResponseEntity.ok(existing);
	}

	@PatchMapping("/{taskId}/complete")
	public ResponseEntity<Task> markComplete(@PathVariable Long taskId) {
		Optional<Task> existingOpt = findById(taskId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		Task existing = existingOpt.get();
		existing.setCompleted(true);
		return ResponseEntity.ok(existing);
	}

	@DeleteMapping("/{taskId}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
		Optional<Task> existingOpt = findById(taskId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		tasks.remove(existingOpt.get());
		return ResponseEntity.noContent().build();
	}

	private Optional<Task> findById(Long id) {
		return tasks.stream().filter(t -> t.getTaskId() != null && t.getTaskId().equals(id)).findFirst();
	}

	private long nextId() {
		return tasks.stream()
				.map(Task::getTaskId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}

	private static String norm(String s) {
		return s == null ? "" : s.trim().toLowerCase();
	}
}


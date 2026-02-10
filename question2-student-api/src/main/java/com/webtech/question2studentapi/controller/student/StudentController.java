package com.webtech.question2studentapi.controller.student;

import com.webtech.question2studentapi.model.student.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	private final List<Student> students = new ArrayList<>(
			List.of(
					new Student(1L, "Amina", "Hassan", "amina@example.com", "Computer Science", 3.8),
					new Student(2L, "Omar", "Khan", "omar@example.com", "Business", 3.1),
					new Student(3L, "Sara", "Ali", "sara@example.com", "Computer Science", 3.4),
					new Student(4L, "Youssef", "Nour", "youssef@example.com", "Engineering", 3.6),
					new Student(5L, "Lina", "Said", "lina@example.com", "Mathematics", 3.9)
			)
	);

	@GetMapping
	public ResponseEntity<List<Student>> getAllStudents() {
		return ResponseEntity.ok(students);
	}

	@GetMapping("/{studentId}")
	public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
		return findById(studentId)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
	}

	@GetMapping("/major/{major}")
	public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
		String m = major == null ? "" : major.trim().toLowerCase();
		List<Student> result = students.stream()
				.filter(s -> s.getMajor() != null && s.getMajor().toLowerCase().equals(m))
				.toList();
		return ResponseEntity.ok(result);
	}

	@GetMapping("/filter")
	public ResponseEntity<List<Student>> filterByMinGpa(@RequestParam("gpa") Double minGpa) {
		double min = minGpa == null ? 0.0 : minGpa;
		List<Student> result = students.stream()
				.filter(s -> s.getGpa() != null && s.getGpa() >= min)
				.toList();
		return ResponseEntity.ok(result);
	}

	@PostMapping
	public ResponseEntity<Student> registerStudent(@RequestBody Student student) {
		if (student.getStudentId() == null) {
			student.setStudentId(nextId());
		}
		students.add(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(student);
	}

	@PutMapping("/{studentId}")
	public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student updated) {
		Optional<Student> existingOpt = findById(studentId);
		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		Student existing = existingOpt.get();
		existing.setFirstName(updated.getFirstName());
		existing.setLastName(updated.getLastName());
		existing.setEmail(updated.getEmail());
		existing.setMajor(updated.getMajor());
		existing.setGpa(updated.getGpa());

		return ResponseEntity.ok(existing);
	}

	private Optional<Student> findById(Long id) {
		return students.stream().filter(s -> s.getStudentId() != null && s.getStudentId().equals(id)).findFirst();
	}

	private long nextId() {
		return students.stream()
				.map(Student::getStudentId)
				.filter(v -> v != null)
				.mapToLong(Long::longValue)
				.max()
				.orElse(0L) + 1L;
	}
}


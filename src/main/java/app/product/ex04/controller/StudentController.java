package app.product.ex04.controller;

import app.product.ex04.model.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
	@GetMapping(produces = {"application/json", "application/xml"})
	public List<Student> getStudents() {
		List<Student> students = new ArrayList<>();
		students.add(new Student("1", "Alice", 85.5f));
		students.add(new Student("2", "Bob", 92.0f));
		students.add(new Student("3", "Carl", 91.0f));
		students.add(new Student("4", "Dave", 96.0f));
		return students;
	}
}

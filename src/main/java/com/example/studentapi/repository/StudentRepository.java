package com.example.studentapi.repository;
import java.util.ArrayList;
import java.util.List;

import com.example.studentapi.entity.Student;
import org.springframework.stereotype.Repository;
@Repository
public class StudentRepository {
	// 1. ArrayList to store Student objects temporarily
		private final ArrayList<Student> students = new ArrayList<>();

		// 2. Save a student
		public Student save(Student student) {
			students.add(student);
			return student;
		}

		// 3. Get all students
		public List<Student> findAll() {
			return new ArrayList<>(students);
		}

		// 4. Find a student using ID (rollno)
		public Student findById(int rollno) {
			for (Student student : students) {
				if (student.getRollno() == rollno) {
					return student;
				}
			}
			return null;
		}

		// 5. Delete a student using ID (rollno)
		public boolean deleteById(int rollno) {
			return students.removeIf(student -> student.getRollno() == rollno);
		}

		// 6. Update student information
		public Student update(int rollno, Student updatedStudent) {
			Student existing = findById(rollno);
			if (existing == null) {
				return null;
			}
			existing.setName(updatedStudent.getName());
			existing.setEmail(updatedStudent.getEmail());
			existing.setContact(updatedStudent.getContact());
			existing.setCgpa(updatedStudent.getCgpa());
			return existing;
		}

}

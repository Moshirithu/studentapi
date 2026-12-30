package com.example.studentapi.service;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.studentapi.repository.StudentRepository;
import com.example.studentapi.entity.Student;
import java.util.List;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	public Student addStudent(Student student) {
	    return repository.save(student);
	}
	
	public List<Student> getAllStudents() {
	    return repository.findAll();
	}
	
	public Student getStudentById(int id) {
	    return repository.findById(id);
	}
	
	public Student updateStudent(int id, Student student) {
	    return repository.update(id, student);
	}
	
	public boolean deleteStudent(int id) {
	    return repository.deleteById(id);
	}
	
	

}

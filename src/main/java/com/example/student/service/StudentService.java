package com.example.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student.exception.ResourceNotFoundException;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository; 


@Service
public class StudentService {

	private final StudentRepository repository;
	
	public StudentService(StudentRepository repository)
	{
		this.repository = repository;
	}
	
	public Student saveStudent(Student student)
	{
		return repository.save(student);
	}
	
	public List<Student> getAllStudents()
	{
		return repository.findAll();
	}
	
	public Student getStudentById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }
	
	public void deleteStudent(Long id)
	{
		repository.deleteById(id);
	}
}

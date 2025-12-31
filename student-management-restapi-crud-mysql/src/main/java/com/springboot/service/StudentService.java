package com.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.model.Student;
import com.springboot.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	//CREATE
	public Student saveStudent(Student student) {
		return repository.save(student);
	}
	
	//READ ALL
	public List<Student> getAllStudents(){
		return repository.findAll();
	}
	
	//READ BY ID
	public Student getStudentById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	//UPDATE
	public Student updateStudent(Long id,Student student) {
		Student existing=repository.findById(id).orElse(null);
		if(existing !=null) {
			existing.setName(student.getName());
			existing.setAge(student.getAge());
			existing.setEmail(student.getEmail());
			existing.setDept(student.getDept());
			existing.setFees(student.getFees());
			existing.setClgname(student.getClgname());
			return repository.save(existing);
			
		}
		return null;
	}
	
	//DELETE
	public void deleteStudent(Long id) {
		repository.deleteById(id);
	}

}

package com.example.zidio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.zidio.DTO.StudentDTO;
import com.example.zidio.entity.Student;
import com.example.zidio.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	public StudentDTO createOrUpdateStudent(StudentDTO dto) {
		Student student=new Student(
				dto.id,
				dto.name,
				dto.email,
				dto.phone,
				dto.qualification,
				dto.resumeURL);
		Student saved=(Student) studentRepository.save(student);
		return mapToDTO(saved);
	}
	public StudentDTO getStudentByEmail(String email) {
		Student student=studentRepository
				.findByEmail(email).orElseThrow(()->new RuntimeException("Student not Found "));
		return mapToDTO(student);
	}
	public StudentDTO getStudentById(Long id) {
		Student student = studentRepository
				.findById(id).orElseThrow(()-> new RuntimeException("student not found"));
		 return mapToDTO(student);
	}

	
	private StudentDTO mapToDTO(Student student) {
		return  new StudentDTO(
				student.getId(),
				student.getName(),
				student.getEmail(),
				student.getPhone(),
				student.getQualification(),
				student.getResumeURL());
				
		
	}


}

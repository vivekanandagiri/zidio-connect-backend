package com.example.zidio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.zidio.entity.Student;

 
@Repository

public interface StudentRepository extends JpaRepository<Student, Integer> {
	Optional<Student> findByEmail(String email);

	Optional<Student> findById(Long id);

}

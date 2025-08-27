package com.example.zidio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.zidio.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User>findByEmail(String email);



}

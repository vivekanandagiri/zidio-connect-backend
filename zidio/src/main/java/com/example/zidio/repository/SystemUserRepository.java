package com.example.zidio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.zidio.entity.SystemUser;

import com.example.zidio.Enum.Role;

@Repository
public interface SystemUserRepository extends JpaRepository<SystemUser, Long> {
	SystemUser findByEmail(String email);
	SystemUser findByRole(Role role);

}

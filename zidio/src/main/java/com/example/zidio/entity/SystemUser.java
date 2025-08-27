package com.example.zidio.entity;


import java.util.stream.Stream;

import com.example.zidio.Enum.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "systemUsers")
public class SystemUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	@Column(unique =true)
	private String email;
	private Role role;
	private boolean isActive;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	public SystemUser(Long id, String name, String email, Role role, boolean isActive) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.role = role;
		this.isActive = isActive;
	}
	
	public SystemUser() {}
	@Override
	public String toString() {
		return "SystemUser [id=" + id + ", name=" + name + ", email=" + email + ", role=" + role + ", isActive="
				+ isActive + "]";
	}
	public Stream<SystemUser> stream() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	

}

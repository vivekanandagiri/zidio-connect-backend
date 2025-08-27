package com.example.zidio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "recruiter")
public class Recruiter {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	private String name;
	private String email;
	private String companyName;
	private String phone;
	private String companyDescription;
	private String companyWebsite;
	//Getter and Setters 
	public long getId() {
		return id;
	}
	public void setId(long id) {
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
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getCompanyDescription() {
		return companyDescription;
	}
	public void setCompanyDescription(String companyDescription) {
		this.companyDescription = companyDescription;
	}
	public String getCompanyWebsite() {
		return companyWebsite;
	}
	public void setCompanyWebsite(String companyWebsite) {
		this.companyWebsite = companyWebsite;
	}
	@Override
	public String toString() {
		return "Recruiter [id=" + id + ", name=" + name + ", email=" + email + ", companyName=" + companyName
				+ ", phone=" + phone + ", companyDescription=" + companyDescription + ", companyWebsite="
				+ companyWebsite + "]";
	}
	//no argument constructor
	public Recruiter() {}
	
	public Recruiter(long id, String name, String email, String companyName, String phone, String companyDescription,
			String companyWebsite) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.companyName = companyName;
		this.phone = phone;
		this.companyDescription = companyDescription;
		this.companyWebsite = companyWebsite;
	}
	
	

}

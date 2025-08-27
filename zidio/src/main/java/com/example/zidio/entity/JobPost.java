package com.example.zidio.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.Date;

import com.example.zidio.Enum.JobType;

import jakarta.persistence.*;

@Entity
@Table(name="JobPosts")

public class JobPost {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id;
	private String jobTitle;
	private String jobDescription;
	private String jobLocation;
	private JobType jobType;
	private String companyName;
	private String postedByemail;
	private Date postedDate;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getJobTitle() {
		return jobTitle;
	}
	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}
	public String getJobDescription() {
		return jobDescription;
	}
	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}
	public String getJobLocation() {
		return jobLocation;
	}
	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
	}

	public JobType getJobType() {
		return jobType;
	}
	public void setJobType(JobType jobType) {
		this.jobType = jobType;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getPostedByemail() {
		return postedByemail;
	}
	public void setPostedByemail(String postedByemail) {
		this.postedByemail = postedByemail;
	}
	public Date getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(Date postedDate) {
		this.postedDate = postedDate;
	}
	
	//constructor
	public JobPost() {
		
	}
	public JobPost(Long id, String jobTitle, String jobDescription, String jobLocation, JobType jobType,
			String companyName, String postedByemail, Date postedDate) {
		this.id = id;
		this.jobTitle = jobTitle;
		this.jobDescription = jobDescription;
		this.jobLocation = jobLocation;
		this.jobType = jobType;
		this.companyName = companyName;
		this.postedByemail = postedByemail;
		this.postedDate = postedDate;
	}
	
	
	

}

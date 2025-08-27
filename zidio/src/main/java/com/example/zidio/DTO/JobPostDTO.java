package com.example.zidio.DTO;

import java.util.Date;

import com.example.zidio.Enum.JobType;

public class JobPostDTO {
	public Long id;
	public String jobTitle;
	public String jobDescription;
	public String jobLocation;
	public JobType jobType;
	public String companyName;
	public String postedByemail;
	public Date postedDate;
	
public JobPostDTO() {}
	public JobPostDTO(Long id, String jobTitle, String jobDescription, String jobLocation,JobType jobType,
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

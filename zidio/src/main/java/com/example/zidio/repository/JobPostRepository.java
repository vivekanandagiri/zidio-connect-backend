package com.example.zidio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.zidio.Enum.JobType;
import com.example.zidio.entity.JobPost;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Long> {
	List<JobPost> findByPostedByemail(String postedByemail);
	List<JobPost> findByJobTitle(String jobTitle);
	List<JobPost>findByJobType(JobType jobType);
	List<JobPost>findByCompanyName(String companyName);
	
	
	

}

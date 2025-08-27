package com.example.zidio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.zidio.DTO.JobPostDTO;
import com.example.zidio.Enum.JobType;
import com.example.zidio.entity.JobPost;
import com.example.zidio.repository.JobPostRepository;

@Service
public class JobPostService {
	@Autowired
	private JobPostRepository jobPostRepository;

	// logic
	// Create the job
	public JobPostDTO postJob(JobPostDTO dto) {
		JobPost jobPost = new JobPost();
		jobPost.setId(dto.id);
		jobPost.setJobTitle(dto.jobTitle);
		jobPost.setJobDescription(dto.jobDescription);
		jobPost.setCompanyName(dto.companyName);
		jobPost.setJobLocation(dto.jobLocation);
		jobPost.setJobType(dto.jobType);
		jobPost.setPostedByemail(dto.postedByemail);
		jobPost.setPostedDate(dto.postedDate);
		JobPost saved = jobPostRepository.save(jobPost);
		return mapToDTO(saved);

	}

	// find by email
	public List<JobPostDTO> getByPostedByEmail(String postedByemail) {
		return jobPostRepository.findByPostedByemail(postedByemail).stream().map(this::mapToDTO)
				.collect(Collectors.toList());
	}

	// Find by job title
	public List<JobPostDTO> getByJobTitle(String title) {
		return jobPostRepository.findByJobTitle(title).stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	// Find by Company Name
	public List<JobPostDTO> getByCompanyName(String companyName) {
		return jobPostRepository.findByCompanyName(companyName).stream().map(this::mapToDTO)
				.collect(Collectors.toList());
	}

	// find by job type
	public List<JobPostDTO> getByJobType(JobType jobType) {
		return jobPostRepository.findByJobType(jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	// Map to DTO
	private JobPostDTO mapToDTO(JobPost job) {
		return new JobPostDTO(
				
				job.getId(), 
				job.getJobTitle(), 
				job.getJobDescription(), 
				job.getJobLocation(),
				job.getJobType(), 
				job.getCompanyName(), 
				job.getPostedByemail(),
				job.getPostedDate());
	}

}

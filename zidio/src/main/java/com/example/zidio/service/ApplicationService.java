package com.example.zidio.service;

import java.io.ObjectInputFilter.Status;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.zidio.DTO.ApplicationDTO;
import com.example.zidio.entity.Application;
import com.example.zidio.repository.ApplicationRepository;


@Service
public class ApplicationService {
	@Autowired
	private ApplicationRepository applicationRepository;
	
	public ApplicationDTO apply(ApplicationDTO dto) {
		Application app=new Application();
		app.setId(dto.id);
		app.setStudentId(dto.studentId);
		app.setJobId(dto.jobId);
		app.setResumeURL(dto.resumeURL);
		app.setStatus(dto.status);
		app.setAppliedDate(dto.appliedDate);
		
		Application savedApp = applicationRepository.save(app);

		// Create and return a new DTO from the saved entity to include the generated ID.
		return new ApplicationDTO(
				savedApp.getId(),
				savedApp.getStudentId(),
				savedApp.getJobId(),
				savedApp.getResumeURL(),
				savedApp.getStatus(),
				savedApp.getAppliedDate()
		);
		
	}
	public List<ApplicationDTO> getApplicationsByStudentId(Long studentId) {
		// Fetch all applications for the student from the repository
		return applicationRepository.findByStudentId(studentId)
				.stream()
				// Map each Application entity to an ApplicationDTO
				.map(app -> new ApplicationDTO(
						app.getId(),
						app.getStudentId(),
						app.getJobId(),
						app.getResumeURL(),
						app.getStatus(),
						app.getAppliedDate()
				))
				// Collect the DTOs into a list
				.collect(Collectors.toList());
	}
	public List<ApplicationDTO>getApplicationByJobId(Long jobId){
		return applicationRepository.findByJobId(jobId).stream().map(app -> new ApplicationDTO(
				app.getId(),
				app.getStudentId(),
				app.getJobId(),
				app.getResumeURL(),
				app.getStatus(),
				app.getAppliedDate()
		))
		// Collect the DTOs into a list
		.collect(Collectors.toList());
		
	}
	public void updateStatus(Long id,Status status) {
		Application app =applicationRepository.findById(id).orElseThrow();
		app.setStatus(status);
		
		applicationRepository.save(app);
		
	}
	
	
	
	
	
	
	
	
	

}

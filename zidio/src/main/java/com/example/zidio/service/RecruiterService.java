package com.example.zidio.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.zidio.DTO.RecruiterDTO;
import com.example.zidio.entity.Recruiter;
import com.example.zidio.repository.RecruiterRepository;
@Service
public class RecruiterService {
	
	@Autowired
	private RecruiterRepository recruiterRepository;
	
	public RecruiterDTO createRecruiter(RecruiterDTO dto) {
		
		Recruiter recruiter=new Recruiter(
				dto.id,
				dto.name,
				dto.email,
				dto.companyName,
				dto.phone,
				dto.companyDescription, 
				dto.companyWebsite);
		recruiter=recruiterRepository.save(recruiter);
		//
		return dto;
		
	}
	public RecruiterDTO getRecruiterByEmail(String email) {
		Recruiter recruiter=recruiterRepository.findByEmail(email);
		if(recruiter==null)return null;
		return new RecruiterDTO(
				recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getCompanyName(),
				recruiter.getPhone(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
		
	}
//	public RecruiterDTO getRecruiterById(Long id) { // 1. Remove the unused 'Object recruiter' parameter
//	    // 2. Fetch the recruiter from the repository
//	    Optional<Recruiter> optionalRecruiter = recruiterRepository.findById(id);
//
//	    // 3. Map the Optional<Recruiter> to an Optional<RecruiterDTO> and return it,
//	    //    or return null if the optional is empty.
//	    return optionalRecruiter.map(recruiter -> new RecruiterDTO(
//	            recruiter.getId(),
//	            recruiter.getName(),
//	            recruiter.getEmail(),
//	            recruiter.getCompanyName(),
//	            recruiter.getPhone(),
//	            recruiter.getCompanyDescription(),
//	            recruiter.getCompanyWebsite()
//	    )).orElse(null); // Returns null if no recruiter was found
//	}
	public RecruiterDTO getRecruiterById(Long id) {
		Optional<Recruiter>optionalRecruiterOptional=recruiterRepository.findById(id);
		if(!optionalRecruiterOptional.isPresent())return null;
		Recruiter recruiter=new Recruiter();
		return new RecruiterDTO(recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(), 
				recruiter.getCompanyName(),
				recruiter.getPhone(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
		
	}
	

}

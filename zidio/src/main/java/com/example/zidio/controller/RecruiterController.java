package com.example.zidio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zidio.DTO.RecruiterDTO;
import com.example.zidio.repository.RecruiterRepository;
import com.example.zidio.service.RecruiterService;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {
	@Autowired
    private  RecruiterRepository recruiterRepository;

	@Autowired
	private RecruiterService recruiterService;

    RecruiterController(RecruiterRepository recruiterRepository) {
        this.recruiterRepository = recruiterRepository;
    }
	
	@PostMapping("/register")
	public ResponseEntity<RecruiterDTO>register(@RequestBody RecruiterDTO dto){
		return ResponseEntity.ok(recruiterService.createRecruiter(dto));
	}
	
	@GetMapping("/{email}")
	public ResponseEntity<RecruiterDTO>getByEmail(@PathVariable String email){
		return ResponseEntity.ok(recruiterService.getRecruiterByEmail(email));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RecruiterDTO>getById(@PathVariable Long id){
		return ResponseEntity.ok(recruiterService.getRecruiterById(id));
	}
	@GetMapping("internal/count")
	ResponseEntity<Long>countRecruiters(){
		return ResponseEntity.ok(recruiterRepository.count());
	}
}

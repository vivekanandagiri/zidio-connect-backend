package com.example.zidio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zidio.DTO.AnalyticResponse;
import com.example.zidio.service.AnalyticsService;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
	@Autowired
	AnalyticsService analyticsService;
	@GetMapping("/summary")
	public ResponseEntity<AnalyticResponse>getSummary(){
		return ResponseEntity.ok(analyticsService.collectData());
	}

}

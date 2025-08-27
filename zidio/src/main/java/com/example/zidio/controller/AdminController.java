package com.example.zidio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.zidio.DTO.SystemUserDTO;
import com.example.zidio.Enum.Role;
import com.example.zidio.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController { 
	@Autowired
	private AdminService adminService;
	
	@GetMapping("/users")
	public ResponseEntity<List<SystemUserDTO>>getAllUsers(){
		
		return ResponseEntity.ok(adminService.getAllUsers());
		}  
	@GetMapping("/users/{role}")
	public ResponseEntity<List<SystemUserDTO>>getByRole(@PathVariable Role role){
		return ResponseEntity.ok(adminService.getUserByRole(role));
	}
	@PutMapping("/users/status/{email}")
	public ResponseEntity<SystemUserDTO> updateUserStatus(
	        @PathVariable String email,
	        @RequestParam boolean isActive) {
	    // Now we pass the actual email and the received isActive status to the service
	    SystemUserDTO updatedUser = adminService.updateStatus(email, isActive); 
	    return ResponseEntity.ok(updatedUser);
	} 
	@PutMapping("/users/{id}/block")
    public ResponseEntity<Void> blockUser(@PathVariable Long id) {
        adminService.blockUser(id);
        return ResponseEntity.ok().build(); // Return a 200 OK with no body
    }
	@PutMapping("/users/{id}/unblock")
    public ResponseEntity<Void> unblockUser(@PathVariable Long id) {
        adminService.unblockUser(id);
        return ResponseEntity.ok().build(); // Return a 200 OK with no body
    }

}

package com.example.zidio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.zidio.DTO.SystemUserDTO;
import com.example.zidio.Enum.Role;
import com.example.zidio.entity.SystemUser;
import com.example.zidio.repository.SystemUserRepository;

@Service
public class AdminService {

	@Autowired
	private SystemUserRepository systemUserRepository;

	public List<SystemUserDTO>getAllUsers(){
		return systemUserRepository.findAll().stream().
				map(this::toDTO).collect(Collectors.toList());}
	
	@Transactional
	public void blockUser(Long id) {
		SystemUser user=systemUserRepository.findById(id).orElseThrow(()->new UsernameNotFoundException("User not found with id"+id));
		user.setActive(false);
		//@Transactional annotation ensures this change is saved automatically.
	}
	//-----------------
	@Transactional
	public void unblockUser(Long id) {
		SystemUser user=systemUserRepository.findById(id).orElseThrow(()->new UsernameNotFoundException("User not found with id"+id));
		user.setActive(true);
	}
	//------------------
	public List<SystemUserDTO>getUserByRole(Role role){
		return systemUserRepository.findByRole(role).stream().map(this::toDTO).collect(Collectors.toList());
	}
	@Transactional
	public SystemUserDTO updateStatus(String email,boolean isActive) {
		SystemUser user=systemUserRepository.findByEmail(email);
		if (user==null)throw new RuntimeException("User not found");
			
		user.setActive(isActive);
		systemUserRepository.save(user);
		return toDTO(user);
	}
	
	private SystemUserDTO toDTO(SystemUser user) {
		return new SystemUserDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.isActive());
	}
	

}

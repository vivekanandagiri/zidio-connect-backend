package com.example.zidio.DTO;

import com.example.zidio.Enum.Role;




public class SystemUserDTO {
	public Long id;
	public String name;
	public String email;
	public Role role;
	public boolean isActive;
	
	public SystemUserDTO(Long id, String name, String email, Role role, boolean isActive) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.role = role;
		this.isActive = isActive;
	}


	

}

package com.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.UserDto;
import com.Entity.User;
import com.Repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository uresp;
	
	public String register(User u) {
		
		User existinguser=uresp.findByUsername(u.getUsername());
		if(existinguser==null) {
			User existingemp=uresp.findByEmpid(u.getEmpid());
			if(existingemp==null) {
			uresp.save(u);
			return "Registration Successful";
			}
			else {
				return "You are already register ..Go for login!!";
			}
		}
		else {
			return "Username is already exists.Please use another one";
		}
	}
	
	public User login(UserDto userdto) {
		User existinguser=uresp.findByUsername(userdto.getUsername());
		if(existinguser==null) {
			return null;
		}
		else {
			if(existinguser.getPassword().equals(userdto.getPassword())) {
				return existinguser;
			}
			else {
				return null;
			}
		}
		
		
	}
	
	

}

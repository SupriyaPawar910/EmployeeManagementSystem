package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.UserDto;
import com.Entity.User;
import com.Service.UserService;

@RestController
@CrossOrigin
public class UserController {
	@Autowired
	UserService userv;
	
	@PostMapping("/register")
	public String register(@RequestBody User u) {
		return userv.register(u);
	}
	//login server post
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserDto userdto) {
		if(userdto.getUsername().equals("admin") && userdto.getPassword().equals("admin@1234"))
		{
			User adminuser=new User();
			adminuser.setRole("admin");
			adminuser.setFirstname("Admin");
			return ResponseEntity.ok(adminuser);
		}
		
		
		
		else {
		
		User existinguser= userv.login(userdto);
		if(existinguser!=null) {
			return ResponseEntity.ok(existinguser);
			
		}
		else {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
			.body("Username or password is invalid");
		}
		}
		 
	}

}

package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.model.AuthRequest;
import com.example.demo.model.Users;
import com.example.demo.repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private AuthenticationManager authManager;
	
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	@Autowired
	private JWTService jwtService;
	public Users register(Users user) {
	    user.setPassword(encoder.encode(user.getPassword()));

	

	    return userRepo.save(user);
	}

	
	
	public String verify(AuthRequest user) {
	    Authentication authentication = authManager.authenticate(
	        new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
	    );

	    if (authentication.isAuthenticated()) {
	        Users foundUser = userRepo.findByUsername(user.getUsername());
	        System.out.println("entered verify");

	        // Include username and role in the JWT
	       // return jwtService.generateToken(foundUser.getUsername(), foundUser.getRole());
	        return jwtService.generateToken(foundUser.getUsername());


	    } else {
	        System.out.println("out of verify");
	        return "fail";
	    }
	}


}


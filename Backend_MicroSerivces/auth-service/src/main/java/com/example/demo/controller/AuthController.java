package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AuthRequest;
import com.example.demo.model.Users;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpServletRequest;



@RestController
@RequestMapping("/api/v1")
public class AuthController {
	@Autowired
	UserService userService;
	@PostMapping("/register")
	public Users register(@RequestBody Users user){
		return userService.register(user);
	}
	
	
	
	@GetMapping("/csrf")
	public CsrfToken detCsrfToken(HttpServletRequest request) {
		System.out.println("entered csrf");
		return (CsrfToken)request.getAttribute("_csrf");
	}
	@GetMapping("/login")
	public ResponseEntity<String> loginNotice() {
	    return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
	                         .body("Use POST to log in — GET not supported.");
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String,String>> login(@RequestBody AuthRequest authrequest){
		String token = userService.verify(authrequest);
		Map<String,String> response= new HashMap<>();
		response.put("token",token);
		return ResponseEntity.ok(response);
	}

}

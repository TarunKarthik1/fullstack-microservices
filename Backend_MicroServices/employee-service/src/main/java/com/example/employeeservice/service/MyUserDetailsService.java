package com.example.employeeservice.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.employeeservice.model.UserPrincipal;
import com.example.employeeservice.model.Users;
import com.example.employeeservice.repository.UserRepo;
@Service
public class MyUserDetailsService implements UserDetailsService {
	@Autowired
	UserRepo usersRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Users user = usersRepo.findByUsername(username);
		if(user== null) {
			System.out.println("no user found");
			throw new UsernameNotFoundException("user not found");
		}
		
		return new UserPrincipal(user);
	}

	
	
}

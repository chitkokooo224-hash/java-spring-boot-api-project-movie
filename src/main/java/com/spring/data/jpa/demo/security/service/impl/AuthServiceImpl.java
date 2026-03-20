package com.spring.data.jpa.demo.security.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.spring.data.jpa.demo.security.model.dto.UserDto;
import com.spring.data.jpa.demo.security.model.entity.Role;
import com.spring.data.jpa.demo.security.model.entity.User;
import com.spring.data.jpa.demo.security.repository.UserRepository;
import com.spring.data.jpa.demo.security.service.AuthService;
import com.spring.data.jpa.demo.security.service.JwtService;
import com.spring.data.jpa.demo.security.util.SecurityUtil;

import jakarta.transaction.Transactional;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	SecurityUtil securityUtil;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtService jwtService;
	
	@Transactional
	@Override
	public void register(UserDto userDto) throws Exception {
		// TODO Auto-generated method stub

		User existingUser = this.userRepository.findByUserName(userDto.getUsername());
		
		if(existingUser != null) {
			throw new Exception("User already existed.");
		} else {
			User user = new User();
			user.setUserName(userDto.getUsername());
			user.setPassword(securityUtil.getHash(userDto.getPassword()));
			
			Role role = new Role();
			role.setRole("ROLE_USER");
			user.getRoles().add(role);
			
			this.userRepository.save(user);
			userDto.setPassword(user.getPassword());
		}
	}

	@Transactional
	@Override
	public String login(UserDto userDto) {
		// TODO Auto-generated method stub
		
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword()));
		
		User user = userRepository.findByUserName(userDto.getUsername());
		
		return jwtService.generateToken(user);
	}

}

package com.spring.data.jpa.demo.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.security.model.dto.UserDto;
import com.spring.data.jpa.demo.security.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	AuthService authService;
	
	@GetMapping(value = "/hello")
	String hello() {
		return "Hello";
	}
	
	@PostMapping(value="/register")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void register(@RequestBody UserDto registerDto) throws Exception {
		authService.register(registerDto);
	}
	
	@PostMapping(value="/login")
	public ResponseEntity<String> login(@RequestBody UserDto loginData){
		return ResponseEntity.ok(authService.login(loginData));
	}
}

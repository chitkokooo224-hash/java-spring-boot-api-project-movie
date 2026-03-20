package com.spring.data.jpa.demo.insert.data.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.spring.data.jpa.demo.security.model.dto.UserDto;
import com.spring.data.jpa.demo.security.service.AuthService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class SecurityRegisterTest {

	@Autowired
	AuthService authService;
	
	/*@Test
	void testUserRegister() throws Exception {
		UserDto user = new UserDto();
		user.setUsername("User");
		user.setPassword("user");
		this.authService.register(user);
	}*/
	
	@Test
	void testUserLogin() throws Exception {
		UserDto user = new UserDto();
		user.setUsername("Admin");
		user.setPassword("admin");
		this.authService.login(user);
	}
}

package com.spring.data.jpa.demo.security.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public String getHash(String plainPassword) {
		return this.passwordEncoder.encode(plainPassword);
	}
}

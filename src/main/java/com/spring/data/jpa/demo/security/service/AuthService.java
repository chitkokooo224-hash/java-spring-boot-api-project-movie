package com.spring.data.jpa.demo.security.service;

import com.spring.data.jpa.demo.security.model.dto.UserDto;

public interface AuthService {
	public void register(UserDto userDto) throws Exception;
	public String login(UserDto userDto);
}

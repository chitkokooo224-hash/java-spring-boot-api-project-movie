package com.spring.data.jpa.demo.security.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.spring.data.jpa.demo.security.model.entity.User;
import com.spring.data.jpa.demo.security.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	UserRepository userRepository;
	
	@Transactional
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		User user = userRepository.findByUserName(username);
		
		if(user == null) {
			throw new UsernameNotFoundException(username);
		}
		return createSpringSecurity(user);
	}
	
	private org.springframework.security.core.userdetails.User createSpringSecurity(User user){
		
		List<GrantedAuthority> grantedAuthorities = user.getRoles()
				.stream()
				.map(role->new SimpleGrantedAuthority(role.getRole()))
				.collect(Collectors.toList());
		
		return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(), grantedAuthorities);
	}

}

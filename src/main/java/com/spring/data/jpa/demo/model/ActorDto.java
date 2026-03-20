package com.spring.data.jpa.demo.model;

import java.util.Date;

import com.spring.data.jpa.demo.enumeration.entity.data.Gender;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class ActorDto {
	
	private Long id;

	private String firstName;
	
	private String lastName;
	
	private String fullName;
	
	private Date birthDate;
	
	private Gender gender;
	
}

package com.spring.data.jpa.demo.model.base.entity;

import java.util.Date;

import org.hibernate.annotations.Formula;

import com.spring.data.jpa.demo.enumeration.entity.data.Gender;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
@MappedSuperclass
public class Human extends BaseEntity {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Column
	private String firstName;
	
	@Column
	private String lastName;
	
	@Formula(value = "CONCAT(first_name,\" \",last_name)")
	private String fullName;
	
	@Column
	private Date birthDate;
	
	@Column
	@Enumerated(EnumType.STRING)
	private Gender gender;

}

package com.spring.data.jpa.demo.security.model.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import com.spring.data.jpa.demo.model.base.entity.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class User extends BaseEntity implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Column
	private String userName;
	
	@Column
	private String password;
	
	@OneToMany(cascade = CascadeType.ALL,
			orphanRemoval = true,
			fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private Set<Role> roles = new HashSet<>();
}

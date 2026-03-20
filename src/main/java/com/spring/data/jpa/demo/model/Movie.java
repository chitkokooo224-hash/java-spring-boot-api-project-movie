package com.spring.data.jpa.demo.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.spring.data.jpa.demo.model.base.entity.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Movie extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Column
	private String title;
	
	@Column
	private Long releasedDate;
	
	@OneToOne(optional = false, 
			fetch = FetchType.LAZY, 
			mappedBy = "movie",
			cascade = CascadeType.ALL)
	private MovieDetails movieDetails;
	
	@ManyToMany(fetch = FetchType.LAZY,
			cascade = {CascadeType.MERGE, CascadeType.PERSIST})
	@JoinTable(name = "actor_in_movie",
			joinColumns = { @JoinColumn(name = "movie_id") },
			inverseJoinColumns = {@JoinColumn(name = "actor_id")})	
	private Set<Actor> actors = new HashSet<>();
	
	@ManyToMany(fetch = FetchType.LAZY,
			cascade = {CascadeType.MERGE, CascadeType.PERSIST})
	@JoinTable(name = "director_in_movie",
			joinColumns = { @JoinColumn(name = "movie_id") },
			inverseJoinColumns = {@JoinColumn(name = "director_id")})	
	private Set<Director> directors = new HashSet<>();
	
	@OneToMany(fetch = FetchType.LAZY,
			cascade = {CascadeType.PERSIST,CascadeType.MERGE},
			orphanRemoval = true)
	@JoinColumn(name = "movie_id")
	private List<Comment> comments = new ArrayList<>();
}

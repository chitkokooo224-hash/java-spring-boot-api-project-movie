package com.spring.data.jpa.demo.model;

import java.util.Date;
import java.util.List;
import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class MovieDto {
	
	private Long id;
	
	@NotBlank(message = "{required.movie.title}")
	@Size(min = 3, max = 100, message = "{size.movie.title}")
	private String title;
	
	@NotNull(message = "{required.movie.releasedDate}")
	private Long releasedDate;
	
	private MovieDetailsDto movieDetails;
	
	private Set<ActorDto> actors;
	
	private Set<DirectorDto> directors;
	
	private List<CommentDto> comments; 
	
	private Date createdAt;
	
	private Date updatedAt;
}

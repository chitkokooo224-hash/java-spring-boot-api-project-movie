package com.spring.data.jpa.demo.service;

import java.util.List;
import java.util.Optional;

import com.spring.data.jpa.demo.model.MovieDto;

public interface MovieService {

	List<MovieDto> getAllMovies();
	Optional<MovieDto> getMovieById(Long movieId);
	MovieDto setMovie(MovieDto movieDto);
	MovieDto updateMovie(MovieDto movieDto);
	MovieDto deleteMovieById(Long movieId);
	MovieDto setActorInMovie(Long movieId, Long actorId);
	MovieDto setDirectorInMovie(Long movieId, Long directorId);
	
}
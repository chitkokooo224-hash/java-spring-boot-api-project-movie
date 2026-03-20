package com.spring.data.jpa.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.repository.MovieDao;

@RestController
@RequestMapping("/api/test")
public class ControllerTesting{
	
	@Autowired
	MovieDao movieDao;
	
	/*@GetMapping
	String testing() {
		return "Testing ok!";
	}*/
	
	@GetMapping
	List<Movie> getAllMovies(){
		return this.movieDao.findAll();
	}
	
	@GetMapping("/{movieId}")
	Movie getMovieById(@PathVariable Long movieId) {
		Optional<Movie> movie = this.movieDao.findById(movieId);
		return movie.get();
	}
}

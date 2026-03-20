package com.spring.data.jpa.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.model.ActorDto;
import com.spring.data.jpa.demo.model.CommentDto;
import com.spring.data.jpa.demo.model.DirectorDto;
import com.spring.data.jpa.demo.model.MovieDto;
import com.spring.data.jpa.demo.service.ActorService;
import com.spring.data.jpa.demo.service.CommentService;
import com.spring.data.jpa.demo.service.DirectorService;
import com.spring.data.jpa.demo.service.MovieService;
import com.spring.data.jpa.demo.validation.exception.DataNotFoundException;
import com.spring.data.jpa.demo.validation.exception.ValidationException;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/movies")
public class MovieController {

	@Autowired
	MovieService movieService;
	
	@Autowired
	ActorService actorService;
	
	@Autowired
	DirectorService directorService;
	
	@Autowired
	CommentService commentService;
	
	@GetMapping
	List<MovieDto> getAllMovies(){
		
		List<MovieDto> movies = this.movieService.getAllMovies();
		
		return movies;
		
	}
	
	@GetMapping("/{movieId}")
	ResponseEntity<MovieDto> getMovieById(@PathVariable Long movieId) throws DataNotFoundException {
		
		Optional<MovieDto> result = this.movieService.getMovieById(movieId);
		
		if(result.isPresent()) {
			
			MovieDto movie = result.get();
			return ResponseEntity.ok(movie);
					
		} else {
			
			throw new DataNotFoundException("Data of movie ID " + movieId + " is not found!");
			
		}
	}
	
	@PostMapping
	ResponseEntity<MovieDto> setMovie(@Valid @RequestBody MovieDto movieDto, BindingResult bindingResult) throws ValidationException {
		
		if(bindingResult.hasErrors()) {
			
			throw new ValidationException(bindingResult.getAllErrors());
			
		} else {

			movieDto = this.movieService.setMovie(movieDto);
			
			return ResponseEntity.status(201).body(movieDto);
		}
		
	}
	
	@PostMapping("/{movieId}/actors/{actorId}")
	ResponseEntity<MovieDto> setActorInMovie(@PathVariable Long movieId, @PathVariable Long actorId) throws DataNotFoundException {
		
		Optional<MovieDto> movieResult = this.movieService.getMovieById(movieId);
		
		Optional<ActorDto> actorResult = this.actorService.getActorById(actorId);
		
		if(movieResult.isPresent() && actorResult.isPresent()) {
			
			MovieDto actorInMovie = this.movieService.setActorInMovie(movieId, actorId);
			
			return ResponseEntity.status(201).body(actorInMovie);
			
		} else if(movieResult.isEmpty() && actorResult.isPresent()){
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " is not found!");
			
		} else if(movieResult.isPresent() && actorResult.isEmpty()) {
			
			throw new DataNotFoundException("Data of actor ID: " + actorId + " is not found!");
			
		} else {
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " and " + "actor ID: " + actorId + " are not found!");
			
		}
	}
	
	@PostMapping("/{movieId}/directors/{directorId}")
	ResponseEntity<MovieDto> setDirectorInMovie(@PathVariable Long movieId, @PathVariable Long directorId) throws DataNotFoundException {
		
		Optional<MovieDto> movieResult = this.movieService.getMovieById(movieId);
		
		Optional<DirectorDto> directorResult = this.directorService.getDirectorById(directorId);
		
		if(movieResult.isPresent() && directorResult.isPresent()) {

			MovieDto directorInMovie = this.movieService.setDirectorInMovie(movieId, directorId);
			
			return ResponseEntity.status(201).body(directorInMovie);
			
		} else if(movieResult.isEmpty() && directorResult.isPresent()){
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " is not found!");
			
		} else if(movieResult.isPresent() && directorResult.isEmpty()) {
			
			throw new DataNotFoundException("Data of director ID: " + directorId + " is not found!");
			
		} else {
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " and " + "director ID: " + directorId + " are not found!");
			
		}
	}
	
	@PostMapping("/comment/{movieId}")
	ResponseEntity<MovieDto> setCommentInMovie(@PathVariable Long movieId, @RequestBody CommentDto comment) throws DataNotFoundException{
		
		Optional<MovieDto> result = this.movieService.getMovieById(movieId);
		if(result.isPresent()) {			
			MovieDto movieDto = this.commentService.setComment(comment, movieId);
			return ResponseEntity.status(200).body(movieDto);
		} else {
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " is not found!");
		}
	}
	
	@PutMapping("/{movieId}")
	ResponseEntity<MovieDto> updateMovie(@PathVariable Long movieId, @RequestBody MovieDto movieDto) throws DataNotFoundException {
		
		Optional<MovieDto> result = this.movieService.getMovieById(movieId);
		
		if(result.isPresent()) {
			
			movieDto.setId(movieId);
			movieDto = this.movieService.updateMovie(movieDto);
			
			return ResponseEntity.status(201).body(movieDto);
			
		} else {
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + "is not found!");
			
		}
	}
	
	@DeleteMapping("/{movieId}")
	ResponseEntity<MovieDto> deleteMovie(@PathVariable Long movieId) throws DataNotFoundException {
		
		Optional<MovieDto> result = this.movieService.getMovieById(movieId);
		
		if(result.isPresent()) {
			
			MovieDto movieDto = this.movieService.deleteMovieById(movieId);
			
			return ResponseEntity.status(200).body(movieDto);
			
		} else {
			
			throw new DataNotFoundException("Data of movie ID: " + movieId + " is not found!");
			
		}
	}
	
	@DeleteMapping("comment/{commentId}")
	ResponseEntity<MovieDto> deleteComment(@PathVariable Long commentId) throws DataNotFoundException{
		Optional<CommentDto> result = this.commentService.getCommentById(commentId);
		if(result.isPresent()) {
			MovieDto movieDto = this.commentService.deleteComment(commentId);
			
			return ResponseEntity.status(200).body(movieDto);
			
		} else {
			throw new DataNotFoundException("Data of comment ID: " + commentId + " not found.");
		}
	}
}

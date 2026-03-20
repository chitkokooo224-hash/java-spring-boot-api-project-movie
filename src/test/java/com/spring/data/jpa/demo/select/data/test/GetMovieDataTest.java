package com.spring.data.jpa.demo.select.data.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.repository.MovieDao;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class GetMovieDataTest {

	@Autowired
	MovieDao movieDao;
	
	@Test
	void getAllMovieTest() {
		List<Movie> movies = this.movieDao.findAll();
		assertTrue(movies.size()>0);
		for(Movie movie : movies) {
			log.info("Movies : " + movie);
		}
	}
	
	@Transactional
	@Test
	void getMovieById() {
		Optional<Movie> movie = this.movieDao.findById(34L);
		assertEquals(34L,movie.get().getId());
		log.info("Movie : " + movie.get());
	}
	
	@Transactional
	@Test
	void getMovieByReleasedDate() {
		List<Movie> movies = this.movieDao.findByReleasedDate(2010L);
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie " + movie);
		
	}
	
	@Transactional
	@Test
	void getMovieByReleasedDateAndTitle() {
		List<Movie> movies = this.movieDao.findByReleasedDateAndTitle(2010L, "Iron Man 2");
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie : " + movie);
	}
	
	@Transactional
	@Test
	void getMovieByReleasedDateOrTitle() {
		List<Movie> movies = this.movieDao.findByReleasedDateOrTitle(2010L, "Iron Man 1");
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie " + movie);
	}
	
	@Transactional
	@Test
	void getMovieByReleasedDateGreaterThan() {
		List<Movie> movies = this.movieDao.findByReleasedDateGreaterThan(2010L);
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie : " + movie);
	}
	
	@Transactional
	@Test
	void getMovieByReleasedDateIn() {
		List<Long> years = new ArrayList<>();
		years.add(2010L);
		years.add(2013L);
		
		List<Movie> movies = this.movieDao.findByReleasedDateIn(years);
		assertTrue(movies.size()> 0);
		for(Movie movie : movies)
			log.info("Movie : " + movie);
	}
	
	@Transactional
	@Test
	void getAllMovieWithQueryMehtod() {
		List<Movie> movies = this.movieDao.getAllMovie();
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie : " + movie);
	}
	
	@Transactional
	@Test
	void getMovieByTitleWithQueryMehtod() {
		Movie movie = this.movieDao.getMovieByTitle("Iron Man 1");
		assertEquals("Iron Man 1", movie.getTitle());
		log.info("Movie : " + movie);
	}
	
	@Transactional
	@Test
	void getMovieByTitleLikeWithQueryMehtod() {
		List<Movie> movies = this.movieDao.getMovieByTitleLike("Iron ");
		assertTrue(movies.size()>0);
		for(Movie movie : movies)
			log.info("Movie : " + movie);
	}
}

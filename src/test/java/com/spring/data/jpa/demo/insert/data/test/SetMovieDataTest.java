package com.spring.data.jpa.demo.insert.data.test;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.spring.data.jpa.demo.enumeration.entity.data.Gender;
import com.spring.data.jpa.demo.model.Actor;
import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.model.MovieDetails;
import com.spring.data.jpa.demo.repository.ActorDao;
import com.spring.data.jpa.demo.repository.MovieDao;

@SpringBootTest
@Rollback(false)
public class SetMovieDataTest {

	@Autowired
	MovieDao movieDao;
	
	@Autowired
	ActorDao actorDao;
	
	void setMovietest() {
		Movie movie = new Movie();
		movie.setTitle("The Little Mermaid");
		this.movieDao.save(movie);
	}
	
	@Test
	void setMovieOneToOneTest() {
		Movie movie = new Movie();
		movie.setTitle("Jatt");
		movie.setReleasedDate(2025L);
		
		MovieDetails movieDetails = new MovieDetails();
		movieDetails.setDetails("This is a Indian action movie.");
		movie.setMovieDetails(movieDetails);
		movieDetails.setMovie(movie);
		
		movieDao.save(movie);
	}
	
	@SuppressWarnings("deprecation")
	@Test
	@Transactional
	void setMovieWithActors() {
		Movie movie = this.movieDao.getById(34L);
		Actor actor1 = actorDao.getById(1L);
		Actor actor2 = actorDao.getById(2L);
		Actor actor3 = actorDao.getById(3L);
		Actor actor4 = actorDao.getById(4L);
		
		actor1.setBirthDate(new Date());
		actor1.setGender(Gender.MALE);
		actor1.getMovies().add(movie);
		
		actor2.setBirthDate(new Date());
		actor2.setGender(Gender.MALE);
		actor2.getMovies().add(movie);
		
		actor3.setBirthDate(new Date());
		actor3.setGender(Gender.MALE);
		actor3.getMovies().add(movie);
		
		actor4.setBirthDate(new Date());
		actor4.setGender(Gender.MALE);
		actor4.getMovies().add(movie);
		
		movie.getActors().add(actor1);
		movie.getActors().add(actor2);
		movie.getActors().add(actor3);
		movie.getActors().add(actor4);
		
		movieDao.save(movie);
		
	}
}

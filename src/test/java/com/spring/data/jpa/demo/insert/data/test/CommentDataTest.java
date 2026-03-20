package com.spring.data.jpa.demo.insert.data.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.spring.data.jpa.demo.model.Comment;
import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.repository.MovieDao;

import jakarta.transaction.Transactional;

@SpringBootTest
@Rollback(false)
public class CommentDataTest {

	@Autowired
	MovieDao movieDao;

	@Transactional
	@Test
	void setComment() {
		Movie movie = this.movieDao.getById(1L);
		Comment c1 = new Comment();
		c1.setComment("I am Iron Man");
		
		movie.getComments().add(c1);
		this.movieDao.save(movie);
	}
}

package com.spring.data.jpa.demo.service.implement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.data.jpa.demo.model.Comment;
import com.spring.data.jpa.demo.model.CommentDto;
import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.model.MovieDto;
import com.spring.data.jpa.demo.model.mapper.Mapper;
import com.spring.data.jpa.demo.repository.CommentDao;
import com.spring.data.jpa.demo.repository.MovieDao;
import com.spring.data.jpa.demo.service.CommentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CommentServiceImpl implements CommentService {

	@Autowired
	CommentDao commentDao;
	
	@Autowired
	MovieDao movieDao;
	
	@Autowired
	Mapper mapper;
	
	@SuppressWarnings("deprecation")
	@Transactional
	@Override
	public MovieDto setComment(CommentDto commentDto, Long movieId) {
		// TODO Auto-generated method stub
		
		//Movie movie = this.mapper.map(movieDto, Movie.class); <- InvalidDataAccessApiUsageException
		
		Movie movie = this.movieDao.getById(movieId); //Satisfied InvalidDataAccessApiUsageException
		
		Comment comment = new Comment();
		comment.setComment(commentDto.getComment());
		
		movie.getComments().add(comment);
		this.movieDao.save(movie);
		
		log.info("Comment " + comment.getComment());
		MovieDto commentInMovie = this.mapper.map(movie, MovieDto.class);
		return commentInMovie;
		
	}

	@SuppressWarnings("deprecation")
	@Override
	public MovieDto deleteComment(Long commentId) {
		// TODO Auto-generated method stub
		
		Comment comment = this.commentDao.getById(commentId);
		Movie movie = this.movieDao.getById(comment.getMovie().getId());
		this.commentDao.deleteById(commentId);
		
		MovieDto movieDto = this.mapper.map(movie, MovieDto.class);
		
		return movieDto;
	}

	@Override
	public Optional<CommentDto> getCommentById(Long commentId) {
		// TODO Auto-generated method stub
		Optional<Comment> result = this.commentDao.findById(commentId);
		if(result.isPresent()) {
			
			CommentDto comment = this.mapper.map(result.get(), CommentDto.class);
			return Optional.of(comment);
			
		} else {
			return Optional.empty();
		}
	}

}

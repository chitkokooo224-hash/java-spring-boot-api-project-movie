package com.spring.data.jpa.demo.service;

import java.util.Optional;

import com.spring.data.jpa.demo.model.CommentDto;
import com.spring.data.jpa.demo.model.MovieDto;

public interface CommentService {
	MovieDto setComment(CommentDto comment, Long movieId);
	MovieDto deleteComment(Long commentId);
	Optional<CommentDto> getCommentById(Long commentId);
}

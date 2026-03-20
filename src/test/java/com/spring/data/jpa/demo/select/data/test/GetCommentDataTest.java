package com.spring.data.jpa.demo.select.data.test;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.spring.data.jpa.demo.model.Comment;
import com.spring.data.jpa.demo.repository.CommentDao;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class GetCommentDataTest {

	@Autowired
	CommentDao commentRepository;
	
	@Test
	public void getAllComments() {
		List<Comment> comment = this.commentRepository.findAll();
		for(Comment c : comment)
			log.info("Comment" + c);
	}
}

package com.spring.data.jpa.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.data.jpa.demo.model.Comment;

public interface CommentDao extends JpaRepository<Comment, Long> {

}

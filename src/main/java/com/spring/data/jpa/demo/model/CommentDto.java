package com.spring.data.jpa.demo.model;

import java.sql.Date;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class CommentDto {

	private Long id;
	
	private String comment;
	
	private Date createdAt;
	
	private Date updatedAt;
}

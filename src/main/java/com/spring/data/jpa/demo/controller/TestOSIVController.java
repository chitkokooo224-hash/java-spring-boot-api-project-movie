package com.spring.data.jpa.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.repository.MovieDao;

@RestController
@RequestMapping(value="api/osiv")
public class TestOSIVController {

	@Autowired
	MovieDao movieDao;
	
	@GetMapping("/movies")
	List<Movie> getAllMovie(){
		return this.movieDao.findAll();
	}
}

package com.spring.data.jpa.demo.service.implement;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.data.jpa.demo.model.Actor;
import com.spring.data.jpa.demo.model.Director;
import com.spring.data.jpa.demo.model.Movie;
import com.spring.data.jpa.demo.model.MovieDto;
import com.spring.data.jpa.demo.model.mapper.Mapper;
import com.spring.data.jpa.demo.repository.ActorDao;
import com.spring.data.jpa.demo.repository.DirectorDao;
import com.spring.data.jpa.demo.repository.MovieDao;
import com.spring.data.jpa.demo.service.MovieService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MovieServiceImpl implements MovieService {

	@Autowired
	MovieDao movieDao;
	
	@Autowired
	ActorDao actorDao;
	
	@Autowired
	DirectorDao directorDao;
	
	@Autowired
	Mapper mapper;
	
	@Transactional
	@Override
	public List<MovieDto> getAllMovies() {
		// TODO Auto-generated method stub
		
		List<Movie> movieEntity = this.movieDao.findAll();
		
		List<MovieDto> movieDto = this.mapper.mapList(movieEntity, MovieDto.class);
		
		return movieDto;
		
	}

	@Transactional
	@Override
	public Optional<MovieDto> getMovieById(Long movieId) {
		// TODO Auto-generated method stub
		
		Optional<Movie> resultEntity = this.movieDao.findById(movieId);
		
		if(resultEntity.isPresent()) {
			
			Movie movieEntity = resultEntity.get();
			MovieDto movieDto = this.mapper.map(movieEntity, MovieDto.class);
			
			return Optional.of(movieDto);
			
		} else {
			
			return Optional.empty();
			
		}		
	}

	@Transactional
	@Override
	public MovieDto setMovie(MovieDto movieDto) {
		// TODO Auto-generated method stub
		
		Movie movieEntity = this.mapper.map(movieDto, Movie.class);
		movieEntity.getMovieDetails().setMovie(movieEntity);		
		this.movieDao.save(movieEntity);
		
		movieDto = this.mapper.map(movieEntity, MovieDto.class);
		
		return movieDto;
	}

	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public MovieDto updateMovie(MovieDto movieDto) {
		// TODO Auto-generated method stub
		
		Movie updateMovieData = this.mapper.map(movieDto, Movie.class);
		Movie originalMovieData = this.movieDao.getById(updateMovieData.getId());
		//log.info("Movie details " + movieEntity.getMovieDetails().getDetails());
		
		if(originalMovieData.getMovieDetails() == null) {
			
			log.info("Null!!!");
			updateMovieData.getMovieDetails().setMovie(updateMovieData);
			this.movieDao.save(updateMovieData);
			
			movieDto = this.mapper.map(updateMovieData, MovieDto.class);
			
			return movieDto;
			
		} else {
			
			originalMovieData.setTitle(updateMovieData.getTitle());
			originalMovieData.setReleasedDate(updateMovieData.getReleasedDate());
			originalMovieData.getMovieDetails().setDetails(updateMovieData.getMovieDetails().getDetails());
			this.movieDao.save(originalMovieData);	
			
			movieDto = this.mapper.map(originalMovieData, MovieDto.class);
			
			return movieDto;	
			
		}		
	}

	@Transactional
	@SuppressWarnings("deprecation")
	@Override
	public MovieDto deleteMovieById(Long movieId) {
		// TODO Auto-generated method stub
		
		Movie movieEntity = this.movieDao.getById(movieId);		
		MovieDto movieDto = this.mapper.map(movieEntity, MovieDto.class);
		this.movieDao.deleteById(movieId);
		
		return movieDto;
		
	}

	@SuppressWarnings("deprecation")
	@Override
	public MovieDto setActorInMovie(Long movieId, Long actorId) {
		// TODO Auto-generated method stub
		
		Movie movie = this.movieDao.getById(movieId);
		Actor actor = this.actorDao.getById(actorId);		
		movie.getActors().add(actor);
		this.movieDao.save(movie);
		
		MovieDto movieDto = this.mapper.map(movie, MovieDto.class);
		
		return movieDto;
		
	}

	@SuppressWarnings("deprecation")
	@Override
	public MovieDto setDirectorInMovie(Long movieId, Long directorId) {
		// TODO Auto-generated method stub
		
		Movie movie = this.movieDao.getById(movieId);
		Director director = this.directorDao.getById(directorId);		
		movie.getDirectors().add(director);
		this.movieDao.save(movie);
		
		MovieDto movieDto = this.mapper.map(movie, MovieDto.class);
		
		return movieDto;
		
	}
}

package com.spring.data.jpa.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.spring.data.jpa.demo.model.Movie;

@Repository
public interface MovieDao extends JpaRepository<Movie, Long> {

	//JPA query methods...................................
	List<Movie> findByReleasedDate(Long year);
	List<Movie> findByReleasedDateAndTitle(Long year, String title);
	List<Movie> findByReleasedDateOrTitle(Long year, String title);
	List<Movie> findByReleasedDateGreaterThan(Long year);
	List<Movie> findByReleasedDateGreaterThanEqual(Long year);
	List<Movie> findByTitleLike(String title);
	List<Movie> findByTitleOrderByReleasedDateDesc(String title);
	List<Movie> findByReleasedDateIn(List<Long> years);
	//.....................................................
	
	//HQL/JPQL query methods...............................
	@Query(value = "select m from Movie m")
	List<Movie> getAllMovie();
	
	@Query(value = "select m from Movie m where m.title=?1")
	Movie getMovieByTitle(String title);
	
	@Query(value = "select m from Movie m where m.title LIKE %?1%")
	List<Movie> getMovieByTitleLike(String title);
	//.....................................................
}

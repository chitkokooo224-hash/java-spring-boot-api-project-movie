package com.spring.data.jpa.demo.service;

import java.util.List;
import java.util.Optional;

import com.spring.data.jpa.demo.model.DirectorDto;

public interface DirectorService {
	List<DirectorDto> getAllDirector();
	Optional<DirectorDto> getDirectorById(Long directorId);
	DirectorDto setDirector(DirectorDto directorDto);
	DirectorDto updateDirector(DirectorDto directorDto);
	DirectorDto deleteDirectorById(Long directorId);
}

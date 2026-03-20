package com.spring.data.jpa.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.model.DirectorDto;
import com.spring.data.jpa.demo.service.DirectorService;

@RestController
@RequestMapping("/api/directors")
public class DirectorController {

	@Autowired
	DirectorService directorService;
	
	@GetMapping()
	List<DirectorDto> getAllDirector(){
		List<DirectorDto> directors = this.directorService.getAllDirector();
		
		return directors;
	}
	
	@GetMapping("/{directorId}")
	DirectorDto getDirectorById(@PathVariable Long directorId) {
		Optional<DirectorDto> result = this.directorService.getDirectorById(directorId);
		if(result.isPresent()) {
			return result.get();
		} else {
			return null;
		}		
	}
	
	@PostMapping()
	DirectorDto setDirector(@RequestBody DirectorDto directorDto) {
		directorDto = this.directorService.setDirector(directorDto);
		return directorDto;
	}
	
	@PutMapping("/{directorId}")
	DirectorDto updateDirector(@PathVariable Long directorId, @RequestBody DirectorDto directorDto) {
		
		Optional<DirectorDto> result = this.directorService.getDirectorById(directorId);
		
		if(result.isPresent()) {
			directorDto.setId(directorId);
			directorDto = this.directorService.updateDirector(directorDto);
			return directorDto;
		} else {
			return null;
		}
	}
	
	@DeleteMapping("/{directorId}")
	DirectorDto deleteActor(@PathVariable Long directorId) {
		
		Optional<DirectorDto> result = this.directorService.getDirectorById(directorId);
		if(result.isPresent()) {
			DirectorDto deleteDirector = this.directorService.deleteDirectorById(directorId);
			return deleteDirector;
		} else {
			return null;
		}
	}
}

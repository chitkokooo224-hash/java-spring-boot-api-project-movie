package com.spring.data.jpa.demo.controller;
import com.spring.data.jpa.demo.service.ActorService;
import com.spring.data.jpa.demo.validation.exception.DataNotFoundException;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.data.jpa.demo.model.ActorDto;

@RestController
@RequestMapping("/api/actors")
public class ActorController {
	
	@Autowired
	ActorService actorService;
	
	@GetMapping()
	List<ActorDto> getAllActor(){
		List<ActorDto> actors = this.actorService.getAllActor();
		
		return actors;
	}
	
	@GetMapping("/{actorId}")
	ResponseEntity<ActorDto> getActorById(@PathVariable Long actorId) throws DataNotFoundException {
		Optional<ActorDto> result = this.actorService.getActorById(actorId);
		if(result.isPresent()) {
			return ResponseEntity.ok(result.get());
		} else {
			throw new DataNotFoundException("Data of actor ID : " + actorId + " is not found!");
		}		
	}
	
	@PostMapping()
	ResponseEntity<ActorDto> setActor(@RequestBody ActorDto actorDto) {
		actorDto = this.actorService.setActor(actorDto);
		return ResponseEntity.status(201).body(actorDto);
	}
	
	@PutMapping("/{actorId}")
	ResponseEntity<ActorDto> updateActor(@PathVariable Long actorId, @RequestBody ActorDto actorDto) throws DataNotFoundException {
		
		Optional<ActorDto> result = this.actorService.getActorById(actorId);
		
		if(result.isPresent()) {
			actorDto.setId(actorId);
			actorDto = this.actorService.updateActor(actorDto);
			return ResponseEntity.status(201).body(actorDto);
		} else {
			throw new DataNotFoundException("Data of actor ID : " + actorId + " is not found!");
		}
	}
	
	@DeleteMapping("/{actorId}")
	ResponseEntity<ActorDto> deleteActor(@PathVariable Long actorId) throws DataNotFoundException {
		
		Optional<ActorDto> result = this.actorService.getActorById(actorId);
		if(result.isPresent()) {
			ActorDto deleteActor = this.actorService.deleteActorById(actorId);
			return ResponseEntity.ok(deleteActor);
		} else {
			throw new DataNotFoundException("Data of actor ID : " + actorId + " is not found!");
		}
	}
}

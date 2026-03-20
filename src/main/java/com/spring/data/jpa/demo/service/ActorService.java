package com.spring.data.jpa.demo.service;

import java.util.List;
import java.util.Optional;

import com.spring.data.jpa.demo.model.ActorDto;

public interface ActorService {
	List<ActorDto> getAllActor();
	Optional<ActorDto> getActorById(Long actorId);
	ActorDto setActor(ActorDto actorDto);
	ActorDto updateActor(ActorDto actorDto);
	ActorDto deleteActorById(Long actorId);
}

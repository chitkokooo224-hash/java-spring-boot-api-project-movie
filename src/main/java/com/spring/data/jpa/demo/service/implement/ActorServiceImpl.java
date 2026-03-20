package com.spring.data.jpa.demo.service.implement;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.data.jpa.demo.model.Actor;
import com.spring.data.jpa.demo.model.ActorDto;
import com.spring.data.jpa.demo.model.mapper.Mapper;
import com.spring.data.jpa.demo.repository.ActorDao;
import com.spring.data.jpa.demo.service.ActorService;

@Service
public class ActorServiceImpl implements ActorService {

	@Autowired
	ActorDao actorDao;
	
	@Autowired
	Mapper mapper;

	@Override
	public List<ActorDto> getAllActor() {
		// TODO Auto-generated method stub
		List<Actor> actorEntity = this.actorDao.findAll();
		List<ActorDto> actors = this.mapper.mapList(actorEntity, ActorDto.class);
		return actors;
	}

	@Override
	public Optional<ActorDto> getActorById(Long actorId) {
		// TODO Auto-generated method stub
		Optional<Actor> actorEntity = this.actorDao.findById(actorId);
		if(actorEntity.isPresent()) {
			ActorDto actorDto = this.mapper.map(actorEntity.get(), ActorDto.class);
			return Optional.of(actorDto);
		} else {
			return Optional.empty();
		}		
	}
	
	@Override
	public ActorDto setActor(ActorDto actorDto) {
		// TODO Auto-generated method stub
		
		Actor actorEntity = this.mapper.map(actorDto, Actor.class);
		this.actorDao.save(actorEntity);
		actorDto = this.mapper.map(actorEntity, ActorDto.class);
		return actorDto;
	}

	@SuppressWarnings("deprecation")
	@Override
	public ActorDto updateActor(ActorDto actorDto) {
		// TODO Auto-generated method stub
		Actor updateData = this.mapper.map(actorDto, Actor.class);
		Actor originalData = this.actorDao.getById(updateData.getId());
		originalData.setFirstName(updateData.getFirstName());
		originalData.setLastName(updateData.getLastName());
		originalData.setBirthDate(updateData.getBirthDate());
		originalData.setGender(updateData.getGender());
		
		this.actorDao.save(originalData);
		
		actorDto = this.mapper.map(originalData, ActorDto.class);
		
		return actorDto;
	}

	@SuppressWarnings("deprecation")
	@Override
	public ActorDto deleteActorById(Long actorId) {
		// TODO Auto-generated method stub
		
		Actor actorEntity = this.actorDao.getById(actorId);
		this.actorDao.deleteById(actorId);
		
		ActorDto actorDto = this.mapper.map(actorEntity, ActorDto.class);
				
		return actorDto;
	}

}

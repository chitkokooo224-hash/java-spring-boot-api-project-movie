package com.spring.data.jpa.demo.service.implement;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.data.jpa.demo.model.Director;
import com.spring.data.jpa.demo.model.DirectorDto;
import com.spring.data.jpa.demo.model.mapper.Mapper;
import com.spring.data.jpa.demo.repository.DirectorDao;
import com.spring.data.jpa.demo.service.DirectorService;

@Service
public class DirectorServiceImpl implements DirectorService {

	@Autowired 
	DirectorDao directorDao;
	
	@Autowired
	Mapper mapper;
	
	@Override
	public List<DirectorDto> getAllDirector() {
		// TODO Auto-generated method stub
		List<Director> directorEntity = this.directorDao.findAll();
		List<DirectorDto> directors = this.mapper.mapList(directorEntity, DirectorDto.class);
		return directors;
	}

	@Override
	public Optional<DirectorDto> getDirectorById(Long directorId) {
		// TODO Auto-generated method stub
		Optional<Director> directorEntity = this.directorDao.findById(directorId);
		if(directorEntity.isPresent()) {
			DirectorDto directorDto = this.mapper.map(directorEntity.get(), DirectorDto.class);
			return Optional.of(directorDto);
		} else {
			return Optional.empty();
		}	
	}

	@Override
	public DirectorDto setDirector(DirectorDto directorDto) {
		// TODO Auto-generated method stub
		Director directorEntity = this.mapper.map(directorDto, Director.class);
		this.directorDao.save(directorEntity);
		directorDto = this.mapper.map(directorEntity, DirectorDto.class);
		return directorDto;
	}

	@SuppressWarnings("deprecation")
	@Override
	public DirectorDto updateDirector(DirectorDto directorDto) {
		// TODO Auto-generated method stub
		Director updateData = this.mapper.map(directorDto, Director.class);
		Director originalData = this.directorDao.getById(updateData.getId());
		originalData.setFirstName(updateData.getFirstName());
		originalData.setLastName(updateData.getLastName());
		originalData.setBirthDate(updateData.getBirthDate());
		originalData.setGender(updateData.getGender());
		
		this.directorDao.save(originalData);
		
		directorDto = this.mapper.map(originalData, DirectorDto.class);
		
		return directorDto;
	}

	@SuppressWarnings("deprecation")
	@Override
	public DirectorDto deleteDirectorById(Long directorId) {
		// TODO Auto-generated method stub
		Director directorEntity = this.directorDao.getById(directorId);
		this.directorDao.deleteById(directorId);
		
		DirectorDto directorDto = this.mapper.map(directorEntity, DirectorDto.class);
				
		return directorDto;
	}

	
}

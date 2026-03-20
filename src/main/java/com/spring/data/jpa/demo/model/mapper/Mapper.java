package com.spring.data.jpa.demo.model.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class Mapper {
	
	public ModelMapper modelMapper = new ModelMapper();
	
	//Map to List
	public <S,T> List<T> mapList(List<S> source, Class<T> targetClass){
		return source.stream().map(element->modelMapper.map(element, targetClass)).collect(Collectors.toList());
	}
	
	//Map to object
	public <D> D map(Object source, Class<D> destinationType) {
		return this.modelMapper.map(source, destinationType);
	}
	
	public ModelMapper getMapper() {
		return this.modelMapper;
	}
}

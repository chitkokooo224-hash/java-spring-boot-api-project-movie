package com.spring.data.jpa.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.data.jpa.demo.model.Director;

@Repository
public interface DirectorDao extends JpaRepository<Director, Long> {

}

package com.spring.data.jpa.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.data.jpa.demo.model.Actor;

@Repository
public interface ActorDao extends JpaRepository<Actor, Long> {

}

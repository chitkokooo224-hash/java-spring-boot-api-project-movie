package com.spring.data.jpa.demo.insert.data.test;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.spring.data.jpa.demo.enumeration.entity.data.Gender;
import com.spring.data.jpa.demo.model.Actor;
import com.spring.data.jpa.demo.repository.ActorDao;

@SpringBootTest
@Rollback(false)
public class SetActorDataTest {

	@Autowired
	ActorDao actorDao;
	
	@Test
	void setActorTest() {
		Actor actor = new Actor();
		
		actor.setFirstName("Actor");
		actor.setLastName("Three");
		actor.setBirthDate(new Date());
		actor.setGender(Gender.FEMALE);
		
		actorDao.save(actor);
	}
}

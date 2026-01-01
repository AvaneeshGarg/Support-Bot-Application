package com.avaneesh.support_bot.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.avaneesh.support_bot.entities.User;

public interface UserRepository extends MongoRepository<User, String>{
	
}

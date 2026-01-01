package com.avaneesh.support_bot.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.avaneesh.support_bot.entities.FAQ;

public interface FaqRepository extends MongoRepository<FAQ, String> {

}

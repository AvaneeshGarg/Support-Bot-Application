package com.avaneesh.support_bot.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.avaneesh.support_bot.entities.ChatMessage;

@Repository
public interface ChatRepository extends MongoRepository<ChatMessage, String> {

}

package com.avaneesh.support_bot.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.avaneesh.support_bot.dto.ChatRequestDTO;
import com.avaneesh.support_bot.dto.ChatResponseDTO;
import com.avaneesh.support_bot.entities.AnalyticsDaily;
import com.avaneesh.support_bot.entities.ChatMessage;
import com.avaneesh.support_bot.repositories.ChatRepository;
import com.avaneesh.support_bot.services.ChatOrchestratorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
	
	private final ChatRepository chatRepository;
	private final ChatOrchestratorService chatOrchestratorService;


	public ChatController(ChatRepository chatRepository, ChatOrchestratorService chatOrchestratorService) {
		super();
		this.chatRepository = chatRepository;
		this.chatOrchestratorService = chatOrchestratorService;
	}

	@PostMapping("/ask")
	public ResponseEntity<ChatResponseDTO> askAI(@Valid @RequestBody ChatRequestDTO request){
		
		ChatMessage message = chatOrchestratorService.handlequery(request.getUserId(), request.getQuery());
		
		ChatResponseDTO response = new ChatResponseDTO(
		        message.getUserId(),
		        message.getQuery(),
		        message.getResponse(),
		        message.isAiGenerated(),
		        message.getResponseSource(),
		        message.getTimestamp(),
		        message.getResponseTime(),
		        message.getLanguage()
		    );
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ChatMessage> getChatById(@PathVariable String id){
		return chatRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping("/chat-list")
	public List<ChatMessage> allChats(){
		return chatRepository.findAll();
	}
	
	@PostMapping
	public ChatMessage createChat(@Valid @RequestBody ChatMessage chatMessage) {
		return chatRepository.save(chatMessage);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteChat(@PathVariable String id){
		if (chatRepository.existsById(id)) {
			chatRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
		
	}
}

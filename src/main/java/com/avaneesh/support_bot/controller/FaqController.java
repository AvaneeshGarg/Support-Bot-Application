package com.avaneesh.support_bot.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.avaneesh.support_bot.entities.FAQ;
import com.avaneesh.support_bot.repositories.FaqRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/faq")
public class FaqController {
	
	private final FaqRepository faqRepository;
	
	public FaqController(FaqRepository faqRepository) {
		super();
		this.faqRepository = faqRepository;
	}

	@GetMapping("/{id}")
	public ResponseEntity<FAQ> faqById(@PathVariable String id) {
		return faqRepository.findById(id)
				.map(ResponseEntity:: ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping("/list-faqs")
	public List<FAQ> faqById() {
		return faqRepository.findAll();	
	}
	
	@PostMapping
	public FAQ createFAQ(@Valid @RequestBody FAQ faq) {
		return faqRepository.save(faq);			
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteFaq(@PathVariable String id){
		if (faqRepository.existsById(id)) {
			faqRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	
}

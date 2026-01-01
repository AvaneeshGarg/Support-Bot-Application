package com.avaneesh.support_bot.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.avaneesh.support_bot.entities.FAQ;
import com.avaneesh.support_bot.repositories.FaqRepository;

@Service
public class FaqResponseService {
	
	private final FaqRepository faqRepository;

	public FaqResponseService(FaqRepository faqRepository) {
		super();
		this.faqRepository = faqRepository;
	}
	
	public Optional<String> getAnswer(String query) {
        return faqRepository.findAll().stream()
                .filter(faq -> faq.getQuestion().equalsIgnoreCase(query))
                .map(FAQ::getAnswer)
                .findFirst();
    }
}

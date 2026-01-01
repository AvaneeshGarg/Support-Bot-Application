package com.avaneesh.support_bot.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponseDTO {
	private String userId;
	private String query;
	private String response;
	private boolean aiGenerated;
	private String responseSource;
	private LocalDateTime timestamp  = LocalDateTime.now();
	private Long responseTime;
	private String language;

	
}

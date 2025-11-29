package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AiServiceByChatClient;
import com.example.demo.service.AiServiceByChatModel;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
@RequestMapping("/ai")
public class AiController {
//	@Autowired
//	AiServiceByChatModel aiService;
	
	@Autowired
	AiServiceByChatClient aiService;

	
	
	@PostMapping(value = "/chat", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
	public String chat(@RequestParam("question") String question) {
		String answerText = aiService.generateText(question);
		return answerText;
	}
	
	@PostMapping(value = "/chat-stream", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE, produces = MediaType.APPLICATION_NDJSON_VALUE)
	public Flux<String> chatStream(@RequestParam("question") String question) {
		Flux<String> answerStreamText = aiService.generateStreamText(question);
		return answerStreamText;
	}
	
	
	
}

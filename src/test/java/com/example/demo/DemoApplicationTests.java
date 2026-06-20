package com.example.demo;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.transaction.annotation.Transactional; 

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature; 
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class DemoApplicationTests {
	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ScoreRepository repository;

	
	private ObjectMapper objectMapper;

	@BeforeEach
	public void clearDatabase() {
		repository.deleteAll();

		this.objectMapper = new ObjectMapper();
		this.objectMapper.registerModule(new JavaTimeModule());
		this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
	}
	@Test
	void WorksEntity() {
		assertNotNull(repository);
	}


	@BeforeEach
	public void setup() {
		repository.deleteAll();
	}

	@Test
	void ConstructorAndGetters() {
		ScoreEntity score = new ScoreEntity("Alice", "e4 e5", 100, LocalDateTime.now());
		assertEquals(0, score.getId()); 
		assertEquals("Alice", score.getPlayerName());
		assertEquals(100, score.getScore());
		assertNotNull(score.getTimestamp());
	}
	@Test
	public void ScorewithMissingFields() throws Exception{
		String invalidJson = "{\"playerName\": \"Alice\"}";

		mockMvc.perform(post("/api/scores")
				.contentType(MediaType.APPLICATION_JSON)
				.content(invalidJson))
				.andExpect(status().isBadRequest());

	}
	@Test
	public void MoreThanAppears() throws Exception {
		mockMvc.perform(post("/api/scores")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"playerName\": \"Alice\", \"score\": 100}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.playerName").value("Alice"))
				.andExpect(jsonPath("$.score").value(100))
				.andExpect(jsonPath("$.timestamp").exists());
	}
}

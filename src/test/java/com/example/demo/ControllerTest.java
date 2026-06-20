package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;


@WebMvcTest(ScoreController.class)
public class ControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ScoreRepository repository;

    private ScoreEntity testEntity;

    @BeforeEach
    void setup() {
        testEntity = new ScoreEntity("Alice", "e4 e5", 1500, LocalDateTime.now());
        testEntity.setId(1L);
    }

    @Test
    void getAllScoresCorrect() throws Exception {
        when(repository.findAll()).thenReturn(Arrays.asList(testEntity));

        mockMvc.perform(get("/api/scores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].playerName", is("Alice")));
    }

    @Test
    void getScoreByIdCorrect() throws Exception {
        when(repository.findById(1L)).thenReturn(Optional.of(testEntity));

        mockMvc.perform(get("/api/scores/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.playerName", is("Alice")));
    }

    @Test
    void IdFails() throws Exception {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/scores/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createScore() throws Exception {
        when(repository.save(any(ScoreEntity.class))).thenReturn(testEntity);

        mockMvc.perform(post("/api/scores")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"playerName\": \"Alice\", \"score\": 1500}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.playerName", is("Alice")));
    }

    @Test
    void createScoreFalse() throws Exception {
        mockMvc.perform(post("/api/scores")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"playerName\": \"Dave\"}"))
                .andExpect(status().isBadRequest());

    }

=
}

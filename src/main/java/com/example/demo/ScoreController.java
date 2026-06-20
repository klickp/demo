package com.example.demo;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/scores")
public class ScoreController {

    private ScoreRepository repository;

    public ScoreController(ScoreRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ScoreEntity> getAllScores() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScoreEntity> getById(@PathVariable long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ScoreEntity> create(@Valid @RequestBody ScoreEntity score) {
        ScoreEntity savedScore = repository.save(score);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedScore);
    }

    @GetMapping("/current-elo")
    public ResponseEntity<Integer> getCurrentElo(@RequestParam String name) {
        Integer currentElo = repository.findCurrentEloByName(name);
        if (currentElo != null) {
            return ResponseEntity.ok(currentElo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }   
    @GetMapping("/averageelo30days")
    public ResponseEntity<Double> getAverageElo30Days(@RequestParam String name) {
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        Double averageElo = repository.findAverageEloLastThirtyDays(name, thirtyDaysAgo);
        if (averageElo != null) {
            return ResponseEntity.ok(averageElo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataJpaTest
public class RepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ScoreRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
    }

    @Test
    void CreatesNewEntity() {
        ScoreEntity newEntity = new ScoreEntity("Alice", "e4 e5", 1500, LocalDateTime.now());
        
        ScoreEntity saved = repository.save(newEntity);
        
        assertNotNull(saved.getId());
        assertEquals("Alice", saved.getPlayerName());
    }

    @Test
    void findByIdCorrect() {
        ScoreEntity entity = new ScoreEntity("Bob", "d4 d5", 1400, LocalDateTime.now());
        entityManager.persist(entity);
        entityManager.flush();
        
        Optional<ScoreEntity> found = repository.findById(entity.getId());
        
        assertTrue(found.isPresent());
        assertEquals("Bob", found.get().getPlayerName());
    }

    @Test
    void findCurrentEloByName() {
        ScoreEntity one = new ScoreEntity("Charlie", "game1", 1400, LocalDateTime.now().minusDays(5));
        ScoreEntity two = new ScoreEntity("Charlie", "game2", 1500, LocalDateTime.now());
        entityManager.persist(one);
        entityManager.persist(two);
        entityManager.flush();
        
        Integer currentElo = repository.findCurrentEloByName("Charlie");
        
        assertEquals(1500, currentElo);
    }

    @Test
    void findAverageEloLastThirtyDaysCorrect() {
        ScoreEntity e1 = new ScoreEntity("Dave", "g1", 1400, LocalDateTime.now().minusDays(5));
        ScoreEntity e2 = new ScoreEntity("Dave", "g2", 1600, LocalDateTime.now().minusDays(3));
        entityManager.persist(e1);
        entityManager.persist(e2);
        entityManager.flush();
        
        Double average = repository.findAverageEloLastThirtyDays("Dave", LocalDateTime.now().minusDays(30));
        
        assertEquals(1500.0, average, 0.01);
    }
}

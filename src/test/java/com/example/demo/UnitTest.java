package com.example.demo;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class UnitTest {

    @Test
    void testConstructor() {
        LocalDateTime timestamp = LocalDateTime.of(2026, 6, 20, 12, 0);
        ScoreEntity entity = new ScoreEntity("Alice", "e4 e5", 1500, timestamp);
        
        assertEquals("Alice", entity.getPlayerName());
        assertEquals(1500, entity.getScore());
        assertEquals(timestamp, entity.getTimestamp());
    }

    @Test
    void Timestamp() {
        ScoreEntity entity = new ScoreEntity();
        assertNotNull(entity.getTimestamp());
    }

    @Test
    void Score() {
        ScoreEntity entity = new ScoreEntity();
        assertEquals(0, entity.getScore());
    }

    @Test
    void EqualsId() {
        ScoreEntity entity1 = new ScoreEntity();
        entity1.setId(1);
        
        ScoreEntity entity2 = new ScoreEntity();
        entity2.setId(1);
        
        assertEquals(entity1, entity2);
    }
}

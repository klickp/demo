package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.Optional;

public interface ScoreRepository extends JpaRepository<ScoreEntity, Long> {
    
    Optional<ScoreEntity> findTopByPlayerNameOrderByTimestampDesc(String playerName);

    @Query(value = "SELECT elo FROM score_entity Where name = :name ORDER BY game_date DESC LIMIT 1", nativeQuery = true)
    Integer findCurrentEloByName(@Param("name") String name);

    @Query(value = "SELECT AVG(elo) FROM score_entity WHERE name = :name AND game_date > :thirtyDaysAgo", nativeQuery = true)
    Double findAverageEloLastThirtyDays(@Param("name") String name, @Param("thirtyDaysAgo") LocalDateTime thirtyDaysAgo);
}

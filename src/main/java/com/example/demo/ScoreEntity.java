package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;

@Entity
@Table(name = "score_entity")
public class ScoreEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name = "name")
    @NotNull
    private String playerName;
    private String pgn;
    @Column(name = "elo")
    @Min(0)
    @NotNull
    private Integer score;
    @Column(name = "game_date")
    private LocalDateTime timestamp;
    
    public ScoreEntity() {
        this.timestamp = LocalDateTime.now();
    }
    
    public ScoreEntity(String playerName, String pgn, int score, LocalDateTime timestamp) {
        this.playerName = playerName;
        this.pgn = pgn;
        this.score = score;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
    }
    public long getId() {return id != null ? id : 0L; }
    public void setId(long id) {this.id = id; }
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }
    public String getPgn() { return pgn; }
    public void setPgn(String pgn) { this.pgn = pgn; }
    public int getScore() { return score != null ? score : 0; }
    public void setScore(int score) { this.score = score; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if(other instanceof ScoreEntity o) return this.id == o.id;
        return false;

    }
    @Override
    public String toString() {
        return String.format("ScoreEntity{id=%d, playerName='%s', score=%d, timestamp=%s, pgn='%s'}", id, playerName, score, timestamp, pgn);
        
    }


}

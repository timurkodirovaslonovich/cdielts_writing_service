
package com.cdielts.writing.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(columnDefinition = "TEXT")
    private String answer1;

    @Column(columnDefinition = "TEXT")
    private String answer2;

    // Many answers -> One student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;

    // Many answers -> One writing question
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "writing_id",
            nullable = false
    )
    private Writing writing;

    // One answer -> Zero or one score
    @JsonIgnore
    @OneToOne(
            mappedBy = "answer",
            fetch = FetchType.LAZY
    )
    private Score score;


    public Answer() {}

    public Answer(
            String answer1,
            String answer2,
            User user,
            Writing writing
    ) {
        this.answer1 = answer1;
        this.answer2 = answer2;
        this.user = user;
        this.writing = writing;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getAnswer1() {
        return answer1;
    }

    public void setAnswer1(String answer1) {
        this.answer1 = answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public void setAnswer2(String answer2) {
        this.answer2 = answer2;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Writing getWriting() {
        return writing;
    }

    public void setWriting(Writing writing) {
        this.writing = writing;
    }

    public Score getScore() {
        return score;
    }

    public void setScore(Score score) {
        this.score = score;
    }
}

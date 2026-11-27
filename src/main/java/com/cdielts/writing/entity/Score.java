
package com.cdielts.writing.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "scores")
public class Score {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(nullable = false)
    private Double overall;

    // Many scores -> One student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;

    // One score -> One submitted answer
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "answer_id",
            nullable = false,
            unique = true
    )
    private Answer answer;


    public Score() {}

    public Score(
            Double overall,
            User user,
            Answer answer
    ) {
        this.overall = overall;
        this.user = user;
        this.answer = answer;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public Double getOverall() {
        return overall;
    }

    public void setOverall(Double overall) {
        this.overall = overall;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }
}

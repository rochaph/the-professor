package com.theprofessor.reviews.domain;

import java.time.Instant;
import java.util.UUID;

public class Review {
    private final UUID id;
    private final UUID teamId;
    private final UUID matchId;
    private final Instant playedAt;
    private ReviewStatus status;

    private Review(UUID id, UUID teamId, UUID matchId, Instant playedAt, ReviewStatus status) {
        this.id = id;
        this.teamId = teamId;
        this.matchId = matchId;
        this.playedAt = playedAt;
        this.status = status;
    }

    public static Review request(UUID teamId, UUID matchId, Instant playedAt, Instant now) {
        if (playedAt.isAfter(now)) {
            throw new IllegalArgumentException("Played at cannot be in the future.");
        }
        return new Review(UUID.randomUUID(), teamId, matchId, playedAt, ReviewStatus.PENDING);
    }

    public void startProcessing() {
        if (status != ReviewStatus.PENDING) {
            throw new IllegalStateException("Review " + id + " cannot start processing in status " + status);
        }
        status = ReviewStatus.PROCESSING;
    }

    public void cancel() {
        if (status != ReviewStatus.PENDING) {
            throw new ReviewCannotBeCancelledException(id, status);
        }
        status = ReviewStatus.CANCELLED;
    }

    public UUID getId() { return id; }
    public UUID getTeamId() { return teamId; }
    public UUID getMatchId() { return matchId; }
    public Instant getPlayedAt() { return playedAt; }
    public ReviewStatus getStatus() { return status; }
}

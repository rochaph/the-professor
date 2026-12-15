package com.theprofessor.reviews.domain;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class ReviewTest {

    private static final Instant NOW = Instant.parse("2026-12-15T15:00:00Z");

    private static Review requestedAt(Instant playedAt) {
        return Review.request(UUID.randomUUID(), UUID.randomUUID(), playedAt, NOW);
    }

    @Test
    void startsPendingWithId() {
        Review review = requestedAt(NOW.minusSeconds(3600));

        assertThat(review.getStatus()).isEqualTo(ReviewStatus.PENDING);
        assertThat(review.getId()).isNotNull();
    }

    @Test
    void rejectsMatchInTheFuture() {
        assertThatThrownBy(() -> requestedAt(NOW.plusSeconds(1)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("Played at cannot be in the future");
    }

    @Test
    void acceptsMatchPlayedRightNow() {
        Review review = requestedAt(NOW);

        assertThat(review.getStatus()).isEqualTo(ReviewStatus.PENDING);
    }

    @Test
    void cancelsPendingReview() {
        Review review = requestedAt(NOW);
        review.cancel();
        assertThat(review.getStatus()).isEqualTo(ReviewStatus.CANCELLED);
    }

    @Test
    void rejectsCancelAfterProcessingStarts() {
        Review review = requestedAt(NOW);
        review.startProcessing();

        assertThatThrownBy(() -> review.cancel())
            .isInstanceOf(ReviewCannotBeCancelledException.class);

        assertThat(review.getStatus()).isEqualTo(ReviewStatus.PROCESSING);
    }
}

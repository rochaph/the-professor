package com.theprofessor.reviews.application.port.in;

import java.time.Instant;
import java.util.UUID;

public record RequestReviewCommand(UUID teamId, UUID matchId, Instant playedAt) {
}

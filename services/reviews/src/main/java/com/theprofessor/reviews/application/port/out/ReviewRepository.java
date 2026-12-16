package com.theprofessor.reviews.application.port.out;

import java.util.Collection;
import java.util.UUID;

import com.theprofessor.reviews.domain.Review;
import com.theprofessor.reviews.domain.ReviewStatus;

public interface ReviewRepository {
    Review save(Review review);
    boolean existsActiveByMatchId(UUID matchId, Collection<ReviewStatus> statuses);
}

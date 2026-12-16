package com.theprofessor.reviews.application.port.in;

import com.theprofessor.reviews.domain.Review;

public interface RequestReviewUseCase {
    Review requestReview(RequestReviewCommand command);
}

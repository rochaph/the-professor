package com.theprofessor.reviews.service;

import java.util.EnumSet;
import java.util.Set;
import java.util.UUID;

import com.theprofessor.reviews.entity.ReviewStatus;
import com.theprofessor.reviews.exception.ReviewAlreadyExistsException;
import com.theprofessor.reviews.exception.ReviewCannotBeCancelledException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.theprofessor.reviews.dto.CreateReviewRequest;
import com.theprofessor.reviews.dto.ReviewResponse;
import com.theprofessor.reviews.entity.Review;
import com.theprofessor.reviews.exception.ReviewNotFoundException;
import com.theprofessor.reviews.repository.ReviewRepository;


@Service
public class ReviewService {
    private static final Set<ReviewStatus> BLOCKING_STATUSES = EnumSet.of(ReviewStatus.PENDING, ReviewStatus.PROCESSING, ReviewStatus.READY);

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Transactional
    public ReviewResponse request(CreateReviewRequest request) {
        if (reviewRepository.existsByMatchIdAndStatusIn(request.matchId(), BLOCKING_STATUSES)) {
            throw new ReviewAlreadyExistsException(request.matchId());
        }

        Review review = new Review(
            request.teamId(),
            request.matchId(),
            request.playedAt().toInstant()
        );

        Review savedReview = reviewRepository.save(review);

        return ReviewResponse.from(savedReview);
    }

    @Transactional(readOnly = true)
    public ReviewResponse findById(UUID id) {
        Review review = reviewRepository.findById(id).orElseThrow(() -> new ReviewNotFoundException(id));
        return ReviewResponse.from(review);
    }

    @Transactional
    public ReviewResponse cancel(UUID id) {
        Review review = reviewRepository.findById(id).orElseThrow(() -> new ReviewNotFoundException(id));

        if(!review.getStatus().equals(ReviewStatus.PENDING)) {
            throw new ReviewCannotBeCancelledException(id, review.getStatus());
        }

        review.setStatus(ReviewStatus.CANCELLED);

        return ReviewResponse.from(review);
    }
}

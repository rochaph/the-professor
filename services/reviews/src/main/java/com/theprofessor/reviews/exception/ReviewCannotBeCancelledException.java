package com.theprofessor.reviews.exception;

import com.theprofessor.reviews.entity.ReviewStatus;

import java.util.UUID;

public class ReviewCannotBeCancelledException extends RuntimeException {
    public ReviewCannotBeCancelledException(UUID uuid, ReviewStatus reviewStatus) {
        super("Review " + uuid + " cannot be cancelled in status " + reviewStatus);
    }
}

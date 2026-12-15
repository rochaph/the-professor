package com.theprofessor.reviews.domain;

import java.util.UUID;

public class ReviewCannotBeCancelledException extends RuntimeException {
    public ReviewCannotBeCancelledException(UUID uuid, ReviewStatus reviewStatus) {
        super("Review " + uuid + " cannot be cancelled in status " + reviewStatus);
    }
}

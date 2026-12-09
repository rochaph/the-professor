package com.theprofessor.reviews.exception;

import java.util.UUID;

public class ReviewAlreadyExistsException extends RuntimeException {
    public ReviewAlreadyExistsException(UUID matchId) {
       super("Match " + matchId + " already has an active review");
    }
}

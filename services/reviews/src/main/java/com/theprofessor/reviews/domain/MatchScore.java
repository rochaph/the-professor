package com.theprofessor.reviews.domain;

public record MatchScore(int team, int opponent) {

    public MatchScore {
        if (team < 0 || opponent < 0) {
            throw new IllegalArgumentException("Invalid score: " + team + "-" + opponent);
        }
        if (team == 0 && opponent == 0) {
            throw new IllegalArgumentException("Score cannot be 0x0.");
        }
    }

}

package com.theprofessor.reviews.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MatchScoreTest {

    @ParameterizedTest
    @CsvSource({"13, 5", "12, 12", "13, 12", "22, 20", "3, 1", "1, 0", "0, 1"})
    void acceptsPossibleScore(int team, int opponent) {
        assertThatCode(() -> new MatchScore(team, opponent)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @CsvSource({"-1, 13", "13, -1", "0, 0"})
    void rejectsImpossibleScore(int team, int opponent) {
        assertThatThrownBy(() -> new MatchScore(team, opponent))
            .isInstanceOf(IllegalArgumentException.class);
    }
}

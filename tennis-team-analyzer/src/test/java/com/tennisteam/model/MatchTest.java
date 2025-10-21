package com.tennisteam.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.beans.BeanProperty;
import java.time.LocalDate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {
    private static Stream<Arguments> MatchesForGetTeamA() {
        return Stream.of(
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB" 24, 7),  "LSU"),
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB", 24, 7),  "LSU"),
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB", 24, 7),  "")
        );
    }

    private static Stream<Arguments> MatchesForGetTeamB() {
        return Stream.of(
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB", 24, 7),  "LSU"),
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB", 24, 7),  "LSU"),
                Arguments.of(new Match(LocalDate.of(2005, 28, 2), "A", "b", "AA", "BB", 24, 7),  "")
        );
    }

    @Test
    void testDate() {
        Match match = new Match(LocalDate.of(2005, 28, 2), "A", "B", "AA", "BB", 24, 7);
        LocalDate date = match.getDate();
        LocalDate expected = LocalDate.of(2005, 28, 2);

        assertEquals(expected, date);
    }
    @ParameterizedTest
    @MethodSource("MatchesForGetTeamA")
    void testGetTeamA(Match match, String expected) {
        String teamA = match.getTeamA();
        assertEquals(expected, teamA);
    }
    @ParameterizedTest
    @MethodSource("MatchesForGetTeamB")
    void testGetTeamB(Match match, String expected) {
        String teamB = match.getTeamB();
        assertEquals(expected, teamB);
    }



}
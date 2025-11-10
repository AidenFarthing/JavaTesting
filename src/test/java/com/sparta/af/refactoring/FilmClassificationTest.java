package com.sparta.af.refactoring;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class FilmClassificationTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 11})
    @DisplayName("getClassificationsByAge, when age under 12, returns U & PG films available")
    public void getClassificationsByAge_AgeUnder12_ReturnsUAndPG(int age) {
        Assertions.assertEquals("U & PG films are available, and 12A films are available if accompanied by an adult",
                FilmClassification.getClassificationsByAge(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {12, 14})
    @DisplayName("getClassificationsByAge, when age between 12 and 14, returns U, PG & 12 films available")
    public void getClassificationsByAge_AgeBetween12And14_ReturnsUAndPGAnd12(int age) {
        Assertions.assertEquals("U, PG & 12/12A films are available.",
                FilmClassification.getClassificationsByAge(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 17})
    @DisplayName("getClassificationsByAge, when age between 15 and 17, returns U, PG, 12 & 15 films available")
    public void getClassificationsByAge_AgeBetween15And17_ReturnsUAndPGAnd12And15(int age) {
        Assertions.assertEquals("U, PG, 12/12A & 15 films are available.",
                FilmClassification.getClassificationsByAge(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {18, 30})
    @DisplayName("getClassificationsByAge, when age 18 or over, returns All films available")
    public void getClassificationsByAge_Age18OrOver_ReturnsAllFilms(int age) {
        Assertions.assertEquals("All films are available.",
                FilmClassification.getClassificationsByAge(age));
    }
}


package com.sparta.af.refactoring;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.ParameterizedTest;

public class appTest {
    @Test
    @DisplayName("getGreeting, when given a time of 21, returns good evening")
    public void getGreeting_GivenATimeOf21_ReturnsGoodEvening(){
        int time = 21;
        String expected = "Good evening!";
        String actual = App.getGreeting(time);
        Assertions.assertEquals(expected, actual);
    }
    @Test
    @DisplayName("getGreeting, when given a time of 15, returns good afternoon")
    public void getGreeting_GivenATimeOf15_ReturnsGoodAfternoon() {
        int time = 15;
        String expected = "Good afternoon!";
        String actual = App.getGreeting(time);
        Assertions.assertEquals(expected, actual);
    }
    @Test
    @DisplayName("getGreeting, when given a time of 08, returns good morning")
    public void getGreeting_GivenATimeOf08_ReturnsGoodMorning() {
        int time = 8;
        String expected = "Good morning!";
        String actual = App.getGreeting(time);
        Assertions.assertEquals(expected, actual);
    }
    @ParameterizedTest
    @ValueSource(ints = {0, 4})
    @DisplayName("getGreeting, when given a time from 0 to 4, returns Good evening")
    public void getGreeting_GivenATimeFrom0To4_ReturnsGoodEvening(int time) {
        Assertions.assertEquals("Good evening!", App.getGreeting(time));
    }

    @ParameterizedTest
    @ValueSource(ints = {5, 11})
    @DisplayName("getGreeting, when given a time from 5 to 11, returns Good morning")
    public void getGreeting_GivenATimeFrom5To11_ReturnsGoodMorning(int time) {
        Assertions.assertEquals("Good morning!", App.getGreeting(time));
    }

    @ParameterizedTest
    @ValueSource(ints = {12, 18})
    @DisplayName("getGreeting, when given a time from 12 to 18, returns Good afternoon")
    public void getGreeting_GivenATimeFrom12To18_ReturnsGoodAfternoon(int time) {
        Assertions.assertEquals("Good afternoon!", App.getGreeting(time));
    }

    @ParameterizedTest
    @ValueSource(ints = {19, 23})
    @DisplayName("getGreeting, when given a time from 19 to 23, returns Good evening")
    public void getGreeting_GivenATimeFrom19To23_ReturnsGoodEvening(int time) {
        Assertions.assertEquals("Good evening!", App.getGreeting(time));
    }
}


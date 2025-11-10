package com.sparta.af;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {
    @Test
    @DisplayName("Given one, return one as a string")
    public void givenOne_Return_OneString() {
        Assertions.assertEquals("1", FizzBuzz.fizzBuzz(1));
    }
    @ParameterizedTest
    @CsvSource(
            {
                    "1,1",
                    "2,2"
            }
    )
    @DisplayName("Given a number, return it as a string")
    public void givenNumber_Return_ItsString(int n, String expected){
        Assertions.assertEquals(expected, FizzBuzz.fizzBuzz(n));
    }
    @Test
    @DisplayName("returns Fizz when given 3")
    void givenThree_Return_Fizz() {
        assertEquals("Fizz", FizzBuzz.fizzBuzz(3));
    }

    @Test
    @DisplayName("returns Fizz when divisible by 3 but not 5")
    void givenANumberDivisibleByThreeButNotFive_Return_Fizz() {
        assertEquals("Fizz", FizzBuzz.fizzBuzz(6));
    }

    @Test
    @DisplayName("returns Buzz when given 5")
    void givenFive_Return_Buzz() {
        assertEquals("Buzz", FizzBuzz.fizzBuzz(5));
    }

    @Test
    @DisplayName("returns Buzz when divisible by 5 but not 3")
    void givenANumberDivisibleByFiveButNotThree_Return_Buzz() {
        assertEquals("Buzz", FizzBuzz.fizzBuzz(10));
    }

    @Test
    @DisplayName("returns FizzBuzz when given 15")
    void givenFifteen_Return_FizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(15));
    }

    @Test
    @DisplayName("returns FizzBuzz when divisible by 15")
    void givenANumberDivisibleByFifteen_Return_FizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.fizzBuzz(30));
    }
}


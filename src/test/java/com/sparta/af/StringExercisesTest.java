package com.sparta.af;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringExercisesTest {

    // ---------- Question 1 ----------
    @Test
    void countWords_basic() {
        String[] words = {"The", "cat", "in", "the", "hat"};
        assertEquals(2, StringExercises.countWords(words, 't'));
    }

    @Test
    void countWords_ignoresCase() {
        String[] words = {"Apple", "ant", "axe", "boat"};
        assertEquals(3, StringExercises.countWords(words, 'A'));
    }

    @Test
    void countWords_handlesNulls() {
        String[] words = {null, "alpha", "", "Art"};
        assertEquals(2, StringExercises.countWords(words, 'a'));
    }

    @Test
    void countWords_nullArray() {
        assertEquals(0, StringExercises.countWords(null, 'x'));
    }


    // ---------- Question 2 ----------
    @Test
    void countWordsInString_basic() {
        assertEquals(2, StringExercises.countWordsInString("The cat in the hat", 't'));
    }

    @Test
    void countWordsInString_mixedCase() {
        assertEquals(3, StringExercises.countWordsInString("apple ant Axe boat", 'a'));
    }

    @Test
    void countWordsInString_blank() {
        assertEquals(0, StringExercises.countWordsInString("   ", 'z'));
    }


    // ---------- Question 3 ----------
    @Test
    void transform_case1() {
        assertEquals("CATHY0123456789", StringExercises.transform("  Cathy", 10));
    }

    @Test
    void transform_case2() {
        assertEquals("0123", StringExercises.transform("", 4));
    }

    @Test
    void transform_case3() {
        assertEquals("PIANO01234567891011", StringExercises.transform(" Piano  ", 12));
    }


    // ---------- Question 4 ----------
    @Test
    void palindrome_trueExamples() {
        assertTrue(StringExercises.isPalindrome("civic"));
        assertTrue(StringExercises.isPalindrome("Madam"));
        assertTrue(StringExercises.isPalindrome("Racecar"));
    }

    @Test
    void palindrome_falseExamples() {
        assertFalse(StringExercises.isPalindrome("hello"));
        assertFalse(StringExercises.isPalindrome("Java"));
    }

    @Test
    void palindrome_emptyOrNullReturnsFalse() {
        assertFalse(StringExercises.isPalindrome(""));
        assertFalse(StringExercises.isPalindrome(null));
    }
}

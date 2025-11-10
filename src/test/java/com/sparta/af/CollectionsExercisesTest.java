package com.sparta.af;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CollectionsExercisesTest {

    // -------- TESTS FOR makeFiveSet --------

    @Test
    void makeFiveSet_basic() {
        HashSet<Integer> expected = new HashSet<>(Arrays.asList(5, 10, 15, 20));
        assertEquals(expected, CollectionsExercises.makeFiveSet(20));
    }

    @Test
    void makeFiveSet_noMultiples() {
        assertTrue(CollectionsExercises.makeFiveSet(4).isEmpty());
    }

    @Test
    void makeFiveSet_negativeMax() {
        assertTrue(CollectionsExercises.makeFiveSet(-10).isEmpty());
    }


    // -------- TESTS FOR longWordList --------

    @Test
    void longWordList_basic() {
        String sentence = "The quick brown fox jumps over sleepy dogs";
        List<String> expected = Arrays.asList("quick", "brown", "jumps", "sleepy");
        assertEquals(expected, CollectionsExercises.longWordList(sentence));
    }

    @Test
    void longWordList_allshort() {
        String sentence = "what is it now";
        List<String> expected = Arrays.asList("");
        assertEquals(expected, CollectionsExercises.longWordList(sentence));
    }

    @Test
    void longWordList_duplicatesAllowed() {
        String sentence = "hello hello hi there hello";
        List<String> expected = Arrays.asList("hello", "hello", "there", "hello");
        assertEquals(expected, CollectionsExercises.longWordList(sentence));
    }

    @Test
    void longWordList_emptyString() {
        assertTrue(CollectionsExercises.longWordList("").isEmpty());
    }

    @Test
    void longWordList_nullString() {
        assertTrue(CollectionsExercises.longWordList(null).isEmpty());
    }

    @Test
    void longWordList_mixedLengths() {
        String sentence = "one two three four five";
        List<String> expected = Arrays.asList("three");
        assertEquals(expected, CollectionsExercises.longWordList(sentence));
    }
}

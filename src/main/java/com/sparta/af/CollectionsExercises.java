package com.sparta.af;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CollectionsExercises {

    // 1. Return all integers between 1 and max (inclusive) divisible by 5.
    public static HashSet<Integer> makeFiveSet(int max) {
        HashSet<Integer> result = new HashSet<>();
        if (max < 1) return result;

        for (int i = 1; i <= max; i++) {
            if (i % 5 == 0) {
                result.add(i);
            }
        }
        return result;
    }

    // 2. Return all words with length >= 5 in order of appearance
    public static List<String> longWordList(String sentence) {
        List<String> result = new ArrayList<>();

        if (sentence == null || sentence.isBlank()) {
            return result;
        }

        String[] words = sentence.split("\\s+");
        for (String word : words) {
            if (word.length() >= 5) {
                result.add(word);
            }
        }
        return result;
    }
}

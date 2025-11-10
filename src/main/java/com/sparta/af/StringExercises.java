package com.sparta.af;

public class StringExercises {

    // ---------- Question 1 ----------
    // Count words which start with a given character (case-insensitive)
    public static int countWords(String[] words, char c) {
        if (words == null) return 0;

        int count = 0;
        char target = Character.toLowerCase(c);

        for (String w : words) {
            if (w != null && !w.isEmpty()) {
                if (Character.toLowerCase(w.charAt(0)) == target) {
                    count++;
                }
            }
        }
        return count;
    }


    // ---------- Question 2 ----------
    // Count words in a String by calling countWords
    public static int countWordsInString(String phrase, char c) {
        if (phrase == null || phrase.isBlank()) return 0;
        String[] split = phrase.trim().split("\\s+");
        return countWords(split, c);
    }


    // ---------- Question 3 ----------
    // Transform string:
    // 1) Trim spaces
    // 2) Upper-case the word
    // 3) Append digits from 0 up to (n-1)
    public static String transform(String s, int n) {
        if (s == null) s = "";
        s = s.trim().toUpperCase();

        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < n; i++) {
            sb.append(i);
        }
        return sb.toString();
    }


    // ---------- Question 4 ----------
    // Palindrome checker
    public static boolean isPalindrome(String s) {
        if (s == null || s.length() == 0) return false;
        s = s.toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}


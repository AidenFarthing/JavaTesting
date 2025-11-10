package com.sparta.af.oop;
import java.util.HashMap;
import java.util.Map;
public class HashmapTest {

    public static void main(String[] args) {

        String message = "The cat in the hat comes back"
                .trim()
                .toLowerCase();

        HashMap<Character, Integer> lettersCount = new HashMap<>();

        // Build frequency map
        for (char c : message.toCharArray()) {
            if (Character.isLetter(c)) {
                lettersCount.merge(c, 1, Integer::sum);
            }
        }

        // Print alphabetically: a=3 etc
        lettersCount.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.println(entry.getKey() + "=" + entry.getValue())
                );
    }
}


package com.sparta.af.refactoring;

public class FilmClassification {

    public static String getClassificationsByAge(int ageOfViewer) {
        // Validate input
        if (ageOfViewer < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + ageOfViewer);
        }
        if (ageOfViewer > 120) {     // Arbitrary cap, just to demonstrate
            throw new IllegalArgumentException("Age is unrealistically high: " + ageOfViewer);
        }

        if (ageOfViewer < 12) {
            return "U & PG films are available, and 12A films are available if accompanied by an adult";
        } else if (ageOfViewer < 15) {
            return "U, PG & 12/12A films are available.";
        } else if (ageOfViewer < 18) {
            return "U, PG, 12/12A & 15 films are available.";
        } else {
            return "All films are available.";
        }
    }
}


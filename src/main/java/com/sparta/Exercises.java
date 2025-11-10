package com.sparta;

public class Exercises {

    // Question 1
    // Returns "It's cold" if < 15 else "It's hot".
    // Now includes sensible validation.
    public static String getForecast(int temp) {
        // Arbitrary realistic bounds; adjust as needed
        if (temp < -100 || temp > 100) {
            throw new IllegalArgumentException("Temperature out of expected range: " + temp);
        }
        return temp < 15 ? "It's cold" : "It's hot";
    }


    // Question 2
    // Returns the average of nums
    // Now throws if input is invalid
    public static double average(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        double sum = 0;
        for (int n : nums) {
            sum += n;
        }
        return sum / nums.length;
    }


    // Question 3
    // Determines ticket type by age
    // Now throws if age < 0
    public static String ticketType(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age must be non-negative");
        }

        if (age < 5) return "Free";
        else if (age <= 12) return "Child";
        else if (age <= 17) return "Student";
        else if (age <= 59) return "Standard";
        else return "OAP";
    }


    // Question 4
    // Grade based on numeric mark
    // Now throws if mark < 0 or > 100
    public static String grade(int mark) {
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark must be between 0 and 100 inclusive");
        }

        if (mark >= 75) return "Pass with Distinction";
        if (mark >= 60) return "Pass with Merit";
        if (mark >= 40) return "Pass";
        return "Fail";
    }


    // Question 5
    // Maximum wedding size based on covid level
    // Now throws if level out of range
    public static int getScottishMaxWeddingNumber(int covidLevel) {
        if (covidLevel < 0 || covidLevel > 4) {
            throw new IllegalArgumentException("Covid level must be between 0 and 4");
        }

        return switch (covidLevel) {
            case 4 -> 20;
            case 3, 2 -> 50;
            case 1 -> 100;
            case 0 -> 200;
            default -> 0;
        };
    }
}

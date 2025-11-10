package com.sparta.af.oop.Animal;

import java.util.ArrayList;

public class ArrTest {
    public static void main(String[] args) {

        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Dog("Fido", 2020, 1, 1, "Fetch"));
        animals.add(new Cat("Fluffy", 2021, 5, 10));

        for (Animal a : animals) {
            System.out.println(a.speak());
            System.out.println(a.toString());
        }
    }
}


package com.sparta.af.oop.Animal;

import java.util.HashSet;
import java.util.Set;

public class Demo {
     static void main(String[] args) {

        Dog d1 = new Dog("Fido", 2020, 1, 1, "Fetch");
        Dog d2 = new Dog("Fido", 2020, 1, 1, "Fetch");

        Set<Dog> dogs = new HashSet<>();
        dogs.add(d1);
        dogs.add(d2);

        System.out.println("HashSet size: " + dogs.size());
        System.out.println("Contents: " + dogs);
    }
}


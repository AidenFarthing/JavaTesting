package com.sparta.af.oop.Animal;

import java.time.LocalDate;
import java.util.Objects;

public class Dog extends Animal {

    private final String favouriteGame;

    public Dog(String name, int year, int month, int day, String favouriteGame) {
        super(name, year, month, day);
        this.favouriteGame = favouriteGame;
    }

    public String getFavouriteGame() {
        return favouriteGame;
    }

    @Override
    public String speak() {
        return "Woof!";
    }

    // ✅ Override equals + hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dog)) return false;
        Dog dog = (Dog) o;
        return Objects.equals(getName(), dog.getName()) &&
                Objects.equals(favouriteGame, dog.favouriteGame);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), favouriteGame);
    }
}


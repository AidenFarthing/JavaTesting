package com.sparta.af.oop.Animal;

import java.time.LocalDate;
import java.time.Period;

public abstract class Animal implements Identifiable {

    private String name;
    private LocalDate birthdate;

    public Animal(String name, int year, int month, int day) {
        this.name = name;
        this.birthdate = LocalDate.of(year, month, day);
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public int getAge() {
        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    // abstract method
    public abstract String speak();

    public String getId() {
        return "No ID given";
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + getAge() + "}";
    }
}


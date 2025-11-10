package com.sparta.af.oop.AnimalTest;
import com.sparta.af.oop.Animal.Dog;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
/*
import java.time.LocalDate;

public class DogTest {

    @Test
    @DisplayName("Constructor sets name and favourite game correctly")
    public void constructor_SetsFieldsCorrectly() {
        Dog d = new Dog("Fido", 2020, 1, 1, "fetch");

        Assertions.assertEquals("Fido", d.getName());
        Assertions.assertEquals("fetch", d.getFavouriteGame());
    }

    @Test
    @DisplayName("setFavouriteGame updates the favourite game")
    public void setFavouriteGame_UpdatesGame() {
        Dog d = new Dog("Fido", 2020, 1, 1, "fetch");
        d.setFavouriteGame("tug");

        Assertions.assertEquals("tug", d.getFavouriteGame());
    }

    @Test
    @DisplayName("Dog speak returns 'Woof!'")
    public void speak_ReturnsWoof() {
        Dog d = new Dog("Fido", 2020, 1, 1, "fetch");

        Assertions.assertEquals("Woof!", d.speak());
    }

    @Test
    @DisplayName("Dog inherits getAge correctly")
    public void getAge_ReturnsCorrectAge() {
        int yearsAgo = 3;
        LocalDate now = LocalDate.now();
        LocalDate dob = now.minusYears(yearsAgo);

        Dog d = new Dog("Fido", dob.getYear(), dob.getMonthValue(), dob.getDayOfMonth(), "fetch");

        Assertions.assertEquals(yearsAgo, d.getAge());
    }
}
*/
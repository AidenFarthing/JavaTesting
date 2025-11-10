package com.sparta.af.oop.AnimalTest;

import com.sparta.af.oop.Animal.Animal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

/*public class AnimalTest {

    @Test
    @DisplayName("Constructor sets name and birthdate correctly")
    public void constructor_SetsFieldsCorrectly() {
        Animal a = new Animal("Fluffy", 2020, 1, 1);

        Assertions.assertEquals("Fluffy", a.getName());
    }

    @Test
    @DisplayName("setName updates the name")
    public void setName_UpdatesName() {
        Animal a = new Animal("Fluffy", 2020, 1, 1);
        a.setName("Fido");

        Assertions.assertEquals("Fido", a.getName());
    }

    @Test
    @DisplayName("getAge returns correct age in years")
    public void getAge_ReturnsCorrectAge() {
        int yearsAgo = 5;
        LocalDate now = LocalDate.now();
        LocalDate dob = now.minusYears(yearsAgo);

        Animal a = new Animal("Oldie", dob.getYear(), dob.getMonthValue(), dob.getDayOfMonth());

        Assertions.assertEquals(yearsAgo, a.getAge());
    }

    @Test
    @DisplayName("speak returns default animal sound")
    public void speak_ReturnsDefault() {
        Animal a = new Animal("Fluffy", 2020, 1, 1);

        Assertions.assertEquals("Animal noise!", a.speak());
    }
}

*/
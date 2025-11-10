package com.sparta.af.oop.AnimalTest;
import com.sparta.af.oop.Animal.Cat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class CatTest {

    @Test
    @DisplayName("Constructor sets name correctly")
    public void constructor_SetsFieldsCorrectly() {
        Cat c = new Cat("Whiskers", 2021, 2, 2);

        Assertions.assertEquals("Whiskers", c.getName());
    }

    @Test
    @DisplayName("Cat speak returns 'Meow!'")
    public void speak_ReturnsMeow() {
        Cat c = new Cat("Whiskers", 2021, 2, 2);

        Assertions.assertEquals("Meow!", c.speak());
    }

    @Test
    @DisplayName("Cat inherits getAge correctly")
    public void getAge_ReturnsCorrectAge() {
        int yearsAgo = 1;
        LocalDate now = LocalDate.now();
        LocalDate dob = now.minusYears(yearsAgo);

        Cat c = new Cat("Whiskers", dob.getYear(), dob.getMonthValue(), dob.getDayOfMonth());

        Assertions.assertEquals(yearsAgo, c.getAge());
    }
}


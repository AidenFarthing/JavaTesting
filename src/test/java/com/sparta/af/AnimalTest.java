package com.sparta.af;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    @DisplayName("setName() sets a valid name successfully")
    void setName_HappyPath() {
        Animal animal = new Animal();
        animal.setName("Bobby");
        assertThat(animal.getName(), is("BOBBY"));
    }

    @Test
    @DisplayName("setName() throws when name is null")
    void setName_SadPath_NullThrows() {
        Animal animal = new Animal();
        assertThrows(NullPointerException.class, () -> animal.setName(null));
    }

    @Test
    @DisplayName("setVaccinationDate() sets valid date successfully")
    void setVaccinationDate_HappyPath() throws ParseException {
        Animal animal = new Animal();
        animal.setVaccinationDate("10-02-2023");

        var expected = new SimpleDateFormat("dd-MM-yyyy").parse("10-02-2023");
        assertThat(animal.getVaccinationDate(), is(expected));
    }

    @Test
    @DisplayName("setVaccinationDate() throws ParseException on invalid date")
    void setVaccinationDate_SadPath_InvalidFormatThrows() {
        Animal animal = new Animal();
        assertThrows(ParseException.class, () -> animal.setVaccinationDate("banana"));
    }
}


package com.sparta.af.oop;
import com.sparta.af.oop.Animal.Identifiable;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Member implements Identifiable {

    private final String firstName;
    private String lastName;
    private final LocalDate joinDate;
    private final String id;

    public Member (String firstName, String lastName, int year, int month, int day, String id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.joinDate = LocalDate.of(year, month, day);
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName(){
        return firstName + " " + lastName;
    }

    public long getMemberDays(){
        return joinDate.until(LocalDate.now(), ChronoUnit.DAYS);
    }

    public String getId() {
        return id;
    }
}

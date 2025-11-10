package com.sparta.af.oop;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
    /*

public class MemberTest {

    @Test
    @DisplayName("getMemberDays returns the correct number of days since joining")
    public void getMemberDaysTest(){
        var today = LocalDate.now();
        var joinDate = today.minusDays(45);
        Member sut   = new Member("Nish", "Mandal", joinDate.getYear(), joinDate.getMonth().getValue(), joinDate.getDayOfMonth());
        var result = sut.getMemberDays();
        Assertions.assertEquals(45, result);
    }

    // Write tests for getFirstName, getFullName, getLastName - cover edge cases.

        @DisplayName("getFirstName should return the correct first name")
        @ParameterizedTest
        @CsvSource({
                "Alice",
                "Bob",
                "'',",        // empty
                "'   '",      // spaces
                "'Anne-Marie'"
        })
        void testGetFirstName(String first) {
            Member member = new Member(first, "Smith", 2025, 1, 1);
            assertEquals(first, member.getFirstName());
        }

        @DisplayName("getLastName should return the correct last name")
        @ParameterizedTest
        @CsvSource({
                "Smith",
                "Jones",
                "'',",        // empty
                "'   '",      // spaces
                "O'Neill"
        })
        void testGetLastName(String last) {
            Member member = new Member("John", last, 2025, 1, 1);
            assertEquals(last, member.getLastName());
        }

        @Test
        @DisplayName("getLastName should reflect updates from setLastName")
        void testSetLastName() {
            Member member = new Member("John", "Smith", 2025, 1, 1);
            member.setLastName("Jones");
            assertEquals("Jones", member.getLastName());
        }

        @DisplayName("getFullName should return 'firstName lastName'")
        @ParameterizedTest
        @CsvSource({
                "John, Smith, John Smith",
                "Alice, Jones, Alice Jones",
                "'', Smith,  Smith",
                "John, '', John ",
                "'', '',  ",
                "'   ', Brown,    Brown",
                "Mary, O'Neill, Mary O'Neill",
                "@@@", "@@@"
        })
        void testGetFullName(String first, String last, String expected) {
            Member member = new Member(first, last, 2025, 1, 1);
            assertEquals(expected, member.getFullName());
        }

        @Test
        @DisplayName("getFullName should update when lastName is changed")
        void testGetFullNameAfterSetLastName() {
            Member member = new Member("John", "Smith", 2025, 1, 1);
            member.setLastName("Brown");
            assertEquals("John Brown", member.getFullName());
        }
    }
*/

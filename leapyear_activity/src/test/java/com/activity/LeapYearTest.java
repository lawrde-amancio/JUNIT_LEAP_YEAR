package com.activity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LeapYearTest {

    @Order(2)
    @Test
    @DisplayName("Year divisible by 400 is a leap year")
    void testIsLeapYear_divisibleBy400_returnsTrue() {
        LeapYear leapYear = new LeapYear(2000);
        assertEquals(true, leapYear.isLeapYear());
    }

    @Order(3)
    @Test
    @DisplayName("Year divisible by 100 but not 400 is not a leap year")
    void testIsLeapYear_divisibleBy100Not400_returnsFalse() {
        LeapYear leapYear = new LeapYear(1900);
        assertEquals(false, leapYear.isLeapYear());
    }

    @Order(4)
    @Test
    @DisplayName("Year divisible by 4 but not 100 is a leap year")
    void testIsLeapYear_divisibleBy4Not100_returnsTrue() {
        LeapYear leapYear = new LeapYear(2016);
        assertEquals(true, leapYear.isLeapYear());
    }

    @Order(5)
    @Test
    @DisplayName("Year not divisible by 4 is not a leap year")
    void testIsLeapYear_notDivisibleBy4_returnsFalse() {
        LeapYear leapYear = new LeapYear(2017);
        assertEquals(false, leapYear.isLeapYear());
    }

    @Order(1)
    @Test
    @DisplayName("Negative year throws IllegalArgumentException")
    void testIsLeapYear_negativeYear_throwsIllegalArgumentException() {
        LeapYear leapYear = new LeapYear(-1);
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            leapYear::isLeapYear
        );
        assertEquals("Year cannot be negative", ex.getMessage());
    }

}

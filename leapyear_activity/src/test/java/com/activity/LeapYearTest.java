package com.activity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LeapYearTest {

    @BeforeAll 
    static void initiliazeBeforeAll() {
        System.out.println("Before All");
    }

    @BeforeEach 
    void initiliazeBeforeEach() {
        System.out.println("Before Each");
    }

    @AfterAll 
    static void tearAfterAll() {
        System.out.println("After All");
    }

    @AfterEach 
    void tearAfterEach() {
        System.out.println("After Each");
    }

    @Order(2)
    @Test
    @DisplayName("Year divisible by 400 is a leap year")
    void testIsLeapYear_divisibleBy400_returnsTrue() {
        System.out.println("Running test: divisible by 400 (2000)");
        LeapYear leapYear = new LeapYear(2000);
        assertEquals(true, leapYear.isLeapYear());
    }

    @Order(3)
    @Test
    @DisplayName("Year divisible by 100 but not 400 is not a leap year")
    void testIsLeapYear_divisibleBy100Not400_returnsFalse() {
        System.out.println(
            "Running test: divisible by 100 but not 400 (1900)");
        LeapYear leapYear = new LeapYear(1900);
        assertEquals(false, leapYear.isLeapYear());
    }

    @Order(4)
    @Test
    @DisplayName("Year divisible by 4 but not 100 is a leap year")
    void testIsLeapYear_divisibleBy4Not100_returnsTrue() {
        System.out.println("Running test: divisible by 4 but not 100 (2016)");
        LeapYear leapYear = new LeapYear(2016);
        assertEquals(true, leapYear.isLeapYear());
    }

    @Order(5)
    @Test
    @DisplayName("Year not divisible by 4 is not a leap year")
    void testIsLeapYear_notDivisibleBy4_returnsFalse() {
        System.out.println("Running test: not divisible by 4 (2017)");
        LeapYear leapYear = new LeapYear(2017);
        assertEquals(false, leapYear.isLeapYear());
    }

    @Order(1)
    @Test
    @DisplayName("Negative year throws IllegalArgumentException")
    void testIsLeapYear_negativeYear_throwsIllegalArgumentException() {
        System.out.println("Running test: negative year (-1)");
        LeapYear leapYear = new LeapYear(-1);
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            leapYear::isLeapYear
        );
        assertEquals("Year cannot be negative", ex.getMessage());
    }

}

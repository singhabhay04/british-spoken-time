package com.britishtime;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeConverterTest {

    @Test
    void testExactHours() {
        assertEquals("one o'clock", TimeConverter.toSpokenForm(LocalTime.of(1, 0)));
        assertEquals("noon", TimeConverter.toSpokenForm(LocalTime.of(12, 0)));
        assertEquals("midnight", TimeConverter.toSpokenForm(LocalTime.of(0, 0)));
    }

    @Test
    void testPastTimes() {
        assertEquals("five past two", TimeConverter.toSpokenForm(LocalTime.of(2, 5)));
        assertEquals("ten past three", TimeConverter.toSpokenForm(LocalTime.of(3, 10)));
        assertEquals("quarter past four", TimeConverter.toSpokenForm(LocalTime.of(4, 15)));
        assertEquals("twenty-five past six", TimeConverter.toSpokenForm(LocalTime.of(6, 25)));
        assertEquals("half past seven", TimeConverter.toSpokenForm(LocalTime.of(7, 30)));
    }

    @Test
    void testToTimes() {
        assertEquals("twenty-five to eight", TimeConverter.toSpokenForm(LocalTime.of(7, 35)));
        assertEquals("twenty to nine", TimeConverter.toSpokenForm(LocalTime.of(8, 40)));
        assertEquals("quarter to ten", TimeConverter.toSpokenForm(LocalTime.of(9, 45)));
        assertEquals("ten to eleven", TimeConverter.toSpokenForm(LocalTime.of(10, 50)));
        assertEquals("five to twelve", TimeConverter.toSpokenForm(LocalTime.of(11, 55)));
    }

    @Test
    void testUncommonMinuteCases() {
        assertEquals("twenty-eight to seven", TimeConverter.toSpokenForm(LocalTime.of(6, 32)));
    }
}

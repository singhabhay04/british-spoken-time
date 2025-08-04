package com.britishtime;

import com.britishtime.util.TimeWords;

import java.time.LocalTime;
import java.util.Map;

public class TimeConverter {

    public static String toSpokenForm(LocalTime time) {
        int hour = time.getHour();
        int minute = time.getMinute();

        if (hour == 0 && minute == 0) return "midnight";
        if (hour == 12 && minute == 0) return "noon";

        int spokenHour = hour % 12 == 0 ? 12 : hour % 12;
        int nextHour = (spokenHour % 12) + 1;

        if (minute == 0) {
            return TimeWords.numberToWord.get(spokenHour) + " o'clock";
        } else if (minute == 15 || minute == 30) {
            return TimeWords.numberToWord.get(minute) + " past " + TimeWords.numberToWord.get(spokenHour);
        } else if (minute == 45) {
            return "quarter to " + TimeWords.numberToWord.get(nextHour);
        } else if (minute < 30) {
            return TimeWords.numberToWord.get(minute) + " past " + TimeWords.numberToWord.get(spokenHour);
        } else {
            return TimeWords.numberToWord.get(60 - minute) + " to " + TimeWords.numberToWord.get(nextHour);
        }
    }
}

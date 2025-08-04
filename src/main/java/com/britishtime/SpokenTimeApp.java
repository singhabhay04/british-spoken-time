package com.britishtime;

import java.time.LocalTime;
import java.util.Scanner;

public class SpokenTimeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter time in HH:mm format: ");
        String input = scanner.nextLine();

        try {
            LocalTime time = LocalTime.parse(input);
            String spoken = TimeConverter.toSpokenForm(time);
            System.out.println("Spoken form: " + spoken);
        } catch (Exception e) {
            System.out.println("Invalid time format.");
        }
    }
}

package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name");

        System.out.print("First name:");
        String firstName = scanner.nextLine();

        System.out.println("Middle name:");
        String middleName = scanner.nextLine();

        System.out.println("Last name:");
        String lastName =  scanner.nextLine();

        System.out.println("Suffix:");
        String suffix = scanner.nextLine();

        String formattedName = firstName.trim();

        if (!middleName.isEmpty()) {
            formattedName = formattedName + " " + middleName.trim() + " " + lastName.trim();
        } else {
            formattedName = formattedName + " " + lastName.trim();
        }

        if (!suffix.isEmpty()) {
            formattedName = formattedName + ", " + suffix.trim();
        }

        System.out.printf(formattedName);
    }

}

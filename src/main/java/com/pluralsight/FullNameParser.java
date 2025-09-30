package com.pluralsight;

import java.sql.SQLOutput;
import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter you name as first last or first middle last: ");
        String name = scanner.nextLine();
        String[] temp = name.split(" ");


        String first = temp[0];

        String middle = temp.length > 2 ? temp[1] : "none";

        String last = temp.length > 2 ? temp[2] : temp[1];

        System.out.printf(
                """
                First name: %s
                Middle name: %s
                Last name: %s
                """,
                first, middle, last);
    }
}

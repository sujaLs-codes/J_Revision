package com.Java_Revision.controlFlow.Switch_Case;

import java.util.Scanner;

public class cases {
    public static void main(String[] args) {
        int num;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number between 1 - 7 :- ");
        num = s.nextInt();
        String dayName;

        switch (num) {
            case 1:
                dayName = "Monday";
                break;

            case 2:
                dayName = "Tuesday";
                break;

            case 3:
                dayName = "Wednesday";
                break;

            case 4:
                dayName = "Thursday";
                break;

            case 5:
                dayName = "Friday";
                break;

            case 6:
                dayName = "Saturday";
                break;

            case 7:
                dayName = "Sunday";
                break;

            default:
                dayName = "Invalid day";
        }

        System.out.println(dayName);
    }
}

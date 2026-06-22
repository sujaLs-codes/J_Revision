package com.Java_Revision.Arrays.Sorting;

import java.util.Arrays;

public class Sort_A_String {
    public static void main(String[] args) {
        String[] colors = {"Cricket", "Baseball", "Football", "Batminton", "Tennis"};

        System.out.println("Entered Sports: " + Arrays.toString(colors));

        Arrays.sort(colors);

        System.out.println("Sorted Sports: " + Arrays.toString(colors));

        System.out.println("\n");
    }
}

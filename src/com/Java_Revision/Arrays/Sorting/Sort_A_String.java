package com.Java_Revision.Arrays.Sorting;

import java.util.Arrays;

public class Sort_A_String {
    public static void main(String[] args) {
        String[] colors = {"Cricket", "Baseball", "Football", "Batminton", "Tennis"};

        System.out.println("Entered Sports: " + Arrays.toString(colors));

        Arrays.sort(colors);

        System.out.println("Sorted Sports: " + Arrays.toString(colors));

        System.out.println("\n");

        int[] arr = {5, 6, 2, 9, 45, 67, 3, 1, 7, 23};
        Arrays.sort(arr);
        System.out.printf("Modified arr[] : %s", Arrays.toString(arr));
    }
}

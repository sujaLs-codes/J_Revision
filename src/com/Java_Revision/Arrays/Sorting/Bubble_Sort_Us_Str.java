package com.Java_Revision.Arrays.Sorting;

import java.util.Scanner;

public class Bubble_Sort_Us_Str {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int size  = scanner.nextInt();
        scanner.nextLine();

        String[] ar = new String[size];
        for (int i = 0; i < ar.length; i++) {
            System.out.print("Enter the employer's name : ");
            ar[i] = scanner.nextLine();
        }

        for (int i = 0; i < ar.length - 1; i++) {
            for (int j = 0; j < ar.length - i - 1; j++) {
                if (ar[j].compareTo(ar[j + 1]) > 0) {
                    String temp = ar[j];
                    ar[j] = ar[j + 1];
                    ar[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSorted Strings are : ");
        for (String x : ar)
        {
            System.out.print(x + " ");
        }
    }
}

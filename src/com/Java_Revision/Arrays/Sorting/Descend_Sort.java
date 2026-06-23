package com.Java_Revision.Arrays.Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Descend_Sort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size :- ");
        Integer size = scanner.nextInt();

        int arr[] = new int[size];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter an element here :- ");
            arr[i] = scanner.nextInt();
        }

        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}

package com.Java_Revision.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Adding_Element_in_Diff_Way {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the size of array :- ");
        int a = s.nextInt();
        s.nextLine();

        String[] arr = new String[a];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter an element here :- ");
            arr[i] = s.nextLine();
        }

        System.out.println("Initial Array: " + Arrays.toString(arr));

        String n = "G";
        List<String> i = new ArrayList<String>(Arrays.asList(arr));
        i.add(n); //Add new element in the arrayList
        arr = i.toArray(arr); //Revert conversion from arraylist to array

        System.out.println("Array with added value : \n" + Arrays.toString(arr));
     }
}

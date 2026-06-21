package com.Java_Revision.Arrays;

import java.util.Scanner;

public class Pre_Allocation_of_Arr {
    public static void main(String[] args) {
        String[] sa = new String[7];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < sa.length; i++) {
            System.out.println("Enter an element here :- ");
            sa[i] = scanner.nextLine();
        }
    }
}

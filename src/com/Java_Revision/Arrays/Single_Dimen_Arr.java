package com.Java_Revision.Arrays;

import java.util.Scanner;

public class Single_Dimen_Arr {
    public static void main(String[] args) {

//        int[] c; //array declaration
//
//        int[] b = new int[5];  // array creation;

        int d[] = {22, 33, 44, 55, 66, 77};

        int a[] = new int[6];

        Scanner s = new Scanner(System.in);
        System.out.println("Enter size : ");


        a[0] = 10;
        a[1] = 20;
        a[3] = 40;
        a[5] = 60;
        a[2] = 30;
        a[4] = 50;

        for (int i = 0; i < d.length; i++) {
            System.out.println(d[i]);
        }

        System.out.println();

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}

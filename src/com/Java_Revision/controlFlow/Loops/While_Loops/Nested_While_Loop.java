package com.Java_Revision.controlFlow.Loops.While_Loops;

public class Nested_While_Loop {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 3) {
            int j = 1;
            while (j <= 5) {
                System.out.println(i + " " + j);
                j++;
            }
            i++;
        }

        System.out.println("\n\n");

        int a = 1;
        while (a <= 10) {
            int b = 1;
            while (b <= 10) {
                System.out.print(a*b + " ");
                b++;
            }
            System.out.println();
            a++;
        }
    }
}

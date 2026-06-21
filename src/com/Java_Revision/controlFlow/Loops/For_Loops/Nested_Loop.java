package com.Java_Revision.controlFlow.Loops.For_Loops;

public class Nested_Loop {
    public static void main(String[] args) {
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 10; j++) {
                System.out.println(i + " " + j);
            }
            System.out.println();
        }
        System.out.println("\n\n");

        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 20; j+=2) {
                System.out.println(i + " " + j);
            }
            System.out.println();
        }
    }
}

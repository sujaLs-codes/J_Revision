package com.Java_Revision.controlFlow.Loops.For_Loops;

public class Star_Triangle_Loop {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("Sujal ");
            }
            System.out.println();
        }

        System.out.println("\n\n");

        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("S ");
            }
            System.out.println();
        }
    }
}

package com.Java_Revision.controlFlow.Loops.For_Loops;

public class Star_Triangle_Loop2 {
    public static void main(String[] args) {
        int term = 30;
        for (int i = 1; i <= term; i++) {
            for (int j = term; j >= i; j--) {
                System.out.print((char) 10084);
            }
            System.out.println();
        }
    }
}

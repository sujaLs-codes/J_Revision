package com.Java_Revision.controlFlow.Loops.While_Loops;

public class Finding_Factorial {
    public static void main(String[] args) {
        int number = 5;

        int fact = 1;

        int i = 1;

        while(i <= number) {
            fact *= i;
            i++;
        }
        System.out.println("Factorial of " + number + " is: " + fact);
    }
}

package com.Java_Revision.controlFlow.Conditional_Statmnt;

public class ternary_Op {
    public static void main(String[] args) {

        // Result = (condition) ? valueIfTrue : valueIfFalse

        int a = 1;
        boolean isEven = a % 2 == 0 ? true : false;
        System.out.println(isEven);

        String even = a % 2 == 0 ? "Even" : "False";
        System.out.println(even);
    }
}

package com.Java_Revision.Data_Types;

public class DT1 {
    public static void main(String[] args) {

        // Simple Numbers datatypes
        int a = 1;
        byte b = 1;
        short c = 1;
        long d = 1;

        System.out.println("Manual number's Datatypes := ");
        System.out.println(c + d);

        short v = 32767; // max value of short
        byte x = 127; // max value of byte
        int z = 2147483647; // max value of int
        long n = 1999999999; // max value of long

        System.out.println("Max value of short: " + Short.MAX_VALUE);
        System.out.println("Max value of byte: " + Byte.MAX_VALUE);
        System.out.println("Max value of integer: " + Integer.MAX_VALUE);//ShortCut to know about it's max value
        System.out.println("Max value of long: " + Long.MAX_VALUE); //ShortCut to know about it's min value
        //System.out.println(v + x + z + n);


        // Decimal Datatypes
        System.out.println("\n\nDecimal number's datatypes := ");
        float s = 34;          // By default it shows you decimal point of this number in output
        System.out.println(s);

        System.out.println("\nMax value of float : " + Float.MAX_VALUE);
        System.out.println("Max value of : double : " + Double.MAX_VALUE);


        // Booleans
        boolean isAdult = false;
        isAdult = true;

        System.out.println("\n" + isAdult);


        //Character
        char h = 's';
        System.out.println("\n" + h);
        System.out.println((char) 10083);

        System.out.println("Max value of char : " + (int) Character.MAX_VALUE);
        System.out.println("Min value of char : " + (int) Character.MIN_VALUE);
    }
}

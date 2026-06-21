package com.Java_Revision.Strings;

public class str {
    public static void main(String[] args) {
        String s1 = "Hello"; // String Literal
        String s2 = new String("Hello"); //Using Constructor

        str s5 = new str();
        str s4 = new str();
                 //
                //---> New keyword is use to allocate some memory in the Heap Memory.
        String str1 = "Prem";
        String str2 = "Prem";
        String str3 = new String("Prem");
        System.out.println(str1);
        System.out.println(str1 == str2); //True (same reference in pool)
        System.out.println(str1 == str3); // false (different objects)
        System.out.println(str1.equals(str3)); //True (same content)


        //Uppercase
        String a = "Hello";
        String b = a.toUpperCase();
        System.out.println("\n" + a);
        System.out.println(b);

        //Length
        System.out.println(a.length());

        // Accessing Characters
        System.out.println(a.charAt(4));

        //Substring
        System.out.println(a.substring(0,4));

        //Contains, startWith, endWith
        System.out.println(a.contains("Worlds"));

        // Replace
        String newTxt = str1.replace("Prem", "Sujal");
        System.out.println(newTxt);
    }
}

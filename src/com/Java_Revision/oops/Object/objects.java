package com.Java_Revision.oops.Object;

class cars{
    String name;    // Field
    void noise() {    // Method
        System.out.println(name + " Vrooom Vroom!");
    }
}
public class objects {
    public static void main(String[] args) {
        cars c = new cars();  //Creating Object
        c.name = "Fortuner";
        c.noise();
    }
}

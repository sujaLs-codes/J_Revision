package com.Java_Revision.oops.Object;

class Student {
    int id;
    String name;
}
public class Object_Init_thro_Refe {
    public static void main(String[] args) {
        Student s = new Student();
        s.id = 10;
        s.name = "sujal";

        System.out.println("Id :- " + s.id + ", Name :- " + s.name);
    }
}

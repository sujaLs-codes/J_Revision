package com.Java_Revision.oops.Object;

class TheBoys{
    int idNo;
    String name;

    // Creating a method to insert record
    void insertRecord(int r, String n) {
        idNo = r;
        name = n;
    }

    //creating a method to display information
    void displayInformation() {
        System.out.println("Id :- " + idNo + ", Name :- " + name);
    }
}
public class Obj_Init_thr_Method {
    public static void main(String[] args) {
        TheBoys boys = new TheBoys();
        TheBoys boys1 = new TheBoys();

        boys.insertRecord(69, "Aditya");
        boys1.insertRecord(96, "Ayush");

        boys.displayInformation();
        boys1.displayInformation();
    }
}

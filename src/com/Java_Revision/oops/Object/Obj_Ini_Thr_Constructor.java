package com.Java_Revision.oops.Object;

class Bag {
    int price;
    String brand;

    public Bag(int price, String brand) {
        this.price = price;
        this.brand = brand;
    }

    public void displayInformation() {
        System.out.println("Price is :-  " + price + " Rs/-");
        System.out.println("Brand Name :-  " + brand);
    }
}
public class Obj_Ini_Thr_Constructor {
    public static void main(String[] args) {
        Bag b = new Bag(899, " Skybag");
        Bag g = new Bag(699, " Asian");

        b.displayInformation();
        g.displayInformation();
    }
}

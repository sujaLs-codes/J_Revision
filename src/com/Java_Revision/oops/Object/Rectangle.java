package com.Java_Revision.oops.Object;

class rect {
    int length;
    int width;

    void insert(int length, int width) {
        this.length = length;
        this.width = width;
    }
    void calculateArea() {
        System.out.println(length * width);
    }
}
public class Rectangle {
    public static void main(String[] args) {
        rect r = new rect();
        rect r1 = new rect();

        r.insert(3, 4);
        r1.insert(2, 5);

        r.calculateArea();
        r1.calculateArea();
    }
}

package com.Java_Revision.oops.Object;

import java.util.Scanner;

public class Arr_Of_Obj2 {
    public static void main(String[] args) {
        Car[] cars;
        Scanner scanner = new Scanner(System.in);
        int index = scanner.nextInt();
        cars = new Car[index];

        cars[0] = new Car(1, "WagonR");
        cars[1] = new Car(2, "Benz");
        cars[2] = new Car(3, "ODI");

        System.out.println("Car Details : ");
        for (int i = 0; i < cars.length; i++) {
            cars[i].display();
        }
    }
}

class Car {
    public int carId;
    public String logo;

    //Car class Constructor
    Car(int carId, String logo) {
        this.carId = carId;
        this.logo = logo;
    }

    public void display() {
        System.out.println("Car ID : " + carId + ", Logo : " + logo);
    }
}

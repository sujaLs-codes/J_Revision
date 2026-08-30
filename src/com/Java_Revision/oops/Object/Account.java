package com.Java_Revision.oops.Object;

class account {
    int acc_no;
    String name;
    float amount;


    // Method to initialize Object
    void insert(int a, String n, float amt) {
        acc_no = a;
        name = n;
        amount = amt;
    }

    void deposit(float amt) {
        amount = amount + amt;
        System.out.println(amt+ "deposited");
    }

    void withdraw(float amt) {
        if(amount < amt) {
            System.out.println("Insufficient Balance");
        } else {
            amount = amount - amt;
            System.out.println(amt + "withdrawn");
        }
    }

    void checkBalance() {
        System.out.println("Balance is :- " + amount);
    }

    void display() {
        System.out.println(acc_no + " " + name + " " + amount);
    }
}
public class Account {
    public static void main(String[] args) {
        account acount = new account();
        acount.insert(802356, "Sujal", 1000);
        acount.display();
        acount.checkBalance();
        acount.deposit(40000);
        acount.checkBalance();
        acount.withdraw(20000);
        acount.checkBalance();
    }
}

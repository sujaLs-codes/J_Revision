package com.Java_Revision.oops.Object;

class Mobile {
    public int model_no;
    public String company;

    public void setData(int model_no, String company) {
        this.model_no = model_no;
        this.company = company;
    }

    public void display() {
        System.out.println("Model No :- " + model_no + ", Company :- " + company);
    }
}
public class Using_Setter2 {
    public static void main(String[] args) {
        Mobile[] mobiles = new Mobile[4];

        mobiles[0] = new Mobile();
        mobiles[1] = new Mobile();
        mobiles[2] = new Mobile();
        mobiles[3] = new Mobile();

        mobiles[0].setData(1001, "Redmi Note 10s");
        mobiles[1].setData(1002, "Vivo Y16");
        mobiles[2].setData(1003, "Motorola G62");
        mobiles[3].setData(1004, "Realme XT");

        System.out.println("Mobile details : ");
        for (int i = 0; i < mobiles.length; i++) {
            mobiles[i].display();
        }
    }
}

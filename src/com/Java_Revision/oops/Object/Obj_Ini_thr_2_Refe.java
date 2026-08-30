package com.Java_Revision.oops.Object;

class Companies {
    int id;
    String names;
}
public class Obj_Ini_thr_2_Refe {
    public static void main(String[] args) {
        Companies st = new Companies();
        Companies st2 = new Companies();
        Companies st3 = new Companies();
        Companies st4 = new Companies();

        st.id = 101;
        st2.id = 102;
        st3.id = 103;
        st4.id = 104;

        st.names = "Amazin";
        st2.names = "Flopkart";
        st3.names = "NETFLEX";
        st4.names = "Macrosoft";

        System.out.println("Id :- " + st2.id + ", Name :- " + st2.names);
        System.out.println("Id :- " + st.id + ", Name :- " + st.names);
        System.out.println("Id :- " + st3.id + ", Name :- " + st3.names);
        System.out.println("Id :- " + st4.id + ", Name :- " + st4.names);

    }
}

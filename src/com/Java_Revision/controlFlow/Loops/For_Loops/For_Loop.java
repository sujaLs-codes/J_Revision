package com.Java_Revision.controlFlow.Loops.For_Loops;

public class For_Loop {
    public static void main(String[] args) {
        for (int i = 0;i <= 50;) {
            System.out.println("Sujal");
        }
    }

    public static class Break_Stat_Loop {
        public static void main(String[] args) {
            aa:
            for (int i = 1; i <= 3; i++) {
                bb:
                for (int j = 1; j <= 3; j++) {
                    if (i == 2 && j == 2) {
                        break bb;
                    }
                    System.out.println(i + " -> " + j);
                }
            }
        }
    }
}

package com.Java_Revision.Arrays;

import java.util.Scanner;

public class Two_Dimensional_Arr {
    public static void main(String[] args) {

        //Classic Way
        int[][] num = new int[2][3];

        num[0][0] = 10;
        num[0][1] = 20;
        num[0][2] = 30;
        num[1][0] = 40;
        num[1][1] = 50;
        num[1][2] = 60;

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }


        //User Define Way
        int a,b;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter no. of rows :- ");
        a = scanner.nextInt();
        System.out.print("Enter no. of columns :- ");
        b = scanner.nextInt();
        int[][] x = new int[a][b];

        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                System.out.print("Enter the Elements here :- ");
                x[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nThe matrix is : ");
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + " ");
                System.out.print("");
            }
            System.out.println("");
        }

        System.out.println("\n\n");

        //Enhanced Way but not fully successed here
        int c,d;
        Scanner scanner1 = new Scanner(System.in);
        System.out.print("Enter no. of rows : ");
        c = scanner1.nextInt();

        System.out.print("Enter no. of columns :- ");
        d = scanner1.nextInt();

        int[][] y = new int[a][b];

        for (int[] row : y) {
            for (int j = 0; j < row.length; j++) {
                System.out.print("Enter the elements here :- ");
                row[j] = scanner1.nextInt();
            }
        }

        System.out.println("\nThe matrix is : ");

        for (int[] row : y) {
            for (int element : row) {
                System.out.println(element + " ");
            }
            System.out.println();
        }
    }
}

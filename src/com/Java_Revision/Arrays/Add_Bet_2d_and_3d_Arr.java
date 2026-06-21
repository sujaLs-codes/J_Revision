package com.Java_Revision.Arrays;

import java.util.Scanner;

public class Add_Bet_2d_and_3d_Arr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Enter the num of layers for making 3D array :- ");
        int layer = scanner.nextInt();
        System.out.print("Enter the num of rows for making 3D array :- ");
        int row = scanner.nextInt();
        System.out.print("Enter the number of columns for making 3D array :- ");
        int col = scanner.nextInt();

        int[][][] arr = new int[layer][row][col];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.print("Enter an element here :- ");
                    arr[i][j][k] = scanner.nextInt();
                }
            }
        }
        System.out.println("\nThe 3D matrix is :- ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.print(arr[i][j][k] + " ");
                    System.out.print("");
                }
                System.out.println("");
            }
            System.out.println("");
        }

        System.out.println("");

        int[][][] arr2 = new int[layer][row][col];
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                for (int k = 0; k < arr2[i][j].length; k++) {
                    System.out.print("Enter an element here for 2nd matrix:- ");
                    arr2[i][j][k] = scanner.nextInt();
                }
            }
        }
        System.out.println("\nThe 3D matrix is :- ");
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                for (int k = 0; k < arr2[i][j].length; k++) {
                    System.out.print(arr2[i][j][k] + " ");
                    System.out.print("");
                }
                System.out.println("");
            }
            System.out.println("");
        }

        System.out.println("Addition of noth 3D matrix is :- ");
        int[][][] arr3 = new int[layer][row][col];
        for (int i = 0; i < arr3.length; i++) {
            for (int j = 0; j < arr3[i].length; j++) {
                for (int k = 0; k < arr3[i][j].length; k++) {
                    arr3[i][j][k] = arr[i][j][k] + arr2[i][j][k];
                    System.out.print(arr3[i][j][k] + " ");
                }
                System.out.println("");
            }
            System.out.println("");
        }
    }
}

package com.Java_Revision.Arrays;

import java.util.Scanner;

public class Three_Dimen_Arr {
    public static void main(String[] args) {

        // Creates a 3D array with 3 layers (blocks), 4 rows, and 2 columns
        int[][][] space = {
                {
                        {1, 2, 3, 4, 5, 6}, {3, 4, 5, 6, 7, 8}, {2, 3, 4, 5, 6, 7} //Layer 0
                },
                {
                        {5, 6, 7, 8, 9, 10}, {7, 8, 9, 10, 11, 12}, {4, 5, 6, 7, 8, 9} //Layer 1
                }
        };

        for (int i = 0; i < space.length; i++)
        {
            for (int j = 0; j < space[i].length; j++)
            {
                for (int k = 0; k < space[i][j].length; k++)
                {
                    System.out.print(space[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }


        //User def

        Scanner s = new Scanner(System.in);
        System.out.print("\tEnter the no. of layers :- ");
        int layer = s.nextInt();

        System.out.print("Enter the no. of rows :- ");
        int row = s.nextInt();

        System.out.print("Enter the no. of columns :- ");
        int col = s.nextInt();

        int[][][] arr = new int[layer][row][col];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                for (int k = 0; k < arr[i][j].length; k++) {
                    System.out.print("Enter the elements for layer :- ");
                    arr[i][j][k] = s.nextInt();
                }
            }
        }

        System.out.println("");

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
    }
}

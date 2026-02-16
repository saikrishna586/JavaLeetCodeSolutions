package com.javapractice.matrix;

import java.util.Scanner;

public class MultiplicationOfMatrix {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Enter Rows of 1st matrix  ");
        int rowOfFirst = scanner.nextInt();
        System.out.println("Enter Column of first matrix and rows of 2nd matrix ");
        int columnOfFirstandrowOfSecond = scanner.nextInt();
        System.out.println("Enter Column of 2nd matrix ");
        int columnOfSecond = scanner.nextInt();

        int[][] matrix1 = new int[rowOfFirst][columnOfFirstandrowOfSecond];
        int[][] matrix2 = new int[columnOfFirstandrowOfSecond][columnOfSecond];


        System.out.println(" enter the matrix 1 ");
        for (int i = 0; i < rowOfFirst; i++) {
            for (int j = 0; j < columnOfFirstandrowOfSecond; j++) {
                matrix1[i][j] = scanner.nextInt();

            }

        }

        System.out.println(" enter the matrix 2 ");
        for (int i = 0; i < columnOfFirstandrowOfSecond; i++) {
            for (int j = 0; j < columnOfSecond; j++) {
                matrix2[i][j] = scanner.nextInt();

            }

        }

        System.out.println(" Print the matrix 1 ");
        for (int i = 0; i < rowOfFirst; i++) {
            for (int j = 0; j < columnOfFirstandrowOfSecond; j++) {
                System.out.print(matrix1[i][j]+"\t");

            }
            System.out.println("");

        }

        System.out.println(" Print the matrix 2 ");
        for (int i = 0; i < columnOfFirstandrowOfSecond; i++) {
            for (int j = 0; j < columnOfSecond; j++) {
                System.out.print(matrix2[i][j]+"\t");

            }
            System.out.println("");

        }


        multiplicationOfMatrix(rowOfFirst, columnOfFirstandrowOfSecond,columnOfSecond, matrix1,matrix2);

}




    private static void multiplicationOfMatrix(int rowOfFirst, int columnOfFirstandrowOfSecond,int columnOfSecond, int[][] matrix1, int[][] matrix2){


        int[][] finalMatrix = new int[rowOfFirst][columnOfSecond];
        for (int i = 0; i < rowOfFirst; i++) {
            for (int j = 0; j < columnOfSecond; j++) {
                for (int k = 0; k < columnOfFirstandrowOfSecond; k++) {
                    finalMatrix[i][j] += matrix1[i][k]*matrix2[k][j];
                }

            }

        }
        System.out.println(" Print Final substracted matrix");
        for (int i = 0; i < rowOfFirst; i++) {
            for (int j = 0; j < columnOfSecond; j++) {
                System.out.print(finalMatrix[i][j]+"\t");

            }
            System.out.println("");

        }


    }



}

package com.javapractice.matrix;

import java.util.Scanner;

public class MatrixFunctions {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Enter Row: ");
        int row = scanner.nextInt();
        System.out.println("Enter Column");
        int column = scanner.nextInt();

        int[][] matrix1 = new int[row][column];
        int[][] matrix2 = new int[row][column];


        System.out.println(" enter the matrix 1 ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                matrix1[i][j] = scanner.nextInt();

            }

        }

        System.out.println(" enter the matrix 2 ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                matrix2[i][j] = scanner.nextInt();

            }

        }

        System.out.println(" Print the matrix 1 ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(matrix1[i][j]+"\t");

            }
            System.out.println("");

        }

        System.out.println(" Print the matrix 2 ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(matrix2[i][j]+"\t");

            }
            System.out.println("");

        }

        addMatrix(row, column, matrix1,matrix2);
        subMatrix(row, column, matrix1,matrix2);
        multiplicationOfMatrix(row, column, matrix1,matrix2);

}

private static void addMatrix(int row, int column, int[][] matrix1, int[][] matrix2){

        int[][] finalMatrix = new int[row][column];
       for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            finalMatrix[i][j] = matrix1[i][j]+matrix2[i][j];
        }

    }
    System.out.println(" Print Final added matrix");
    for (int i = 0; i < row; i++) {
        for (int j = 0; j < column; j++) {
            System.out.print(finalMatrix[i][j]+"\t");

        }
        System.out.println("");

    }


}


    private static void subMatrix(int row, int column, int[][] matrix1, int[][] matrix2){

        int[][] finalMatrix = new int[row][column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                finalMatrix[i][j] = matrix1[i][j]-matrix2[i][j];
            }

        }
        System.out.println(" Print Final substracted matrix");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(finalMatrix[i][j]+"\t");

            }
            System.out.println("");

        }


    }


    private static void multiplicationOfMatrix(int row, int column, int[][] matrix1, int[][] matrix2){

        int[][] finalMatrix = new int[row][column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                finalMatrix[i][j] = matrix1[i][j]-matrix2[i][j];
            }

        }
        System.out.println(" Print Final substracted matrix");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(finalMatrix[i][j]+"\t");

            }
            System.out.println("");

        }


    }



}

package com.javapractice.string;

import java.util.Scanner;

public class NumberPyramid {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println(" No of Rows to create pyramid: ");
        int input = scanner.nextInt();
        NumberPyramid numberPyramid = new NumberPyramid();
        /*numberPyramid.createNumPyramid(input);
        numberPyramid.createNumSeQPyramid(input);
        numberPyramid.createNumSeqAndminPyramid(input);
        numberPyramid.createNumSeqAndAcsPyramid(input);*/
        numberPyramid.createNumAndAcsPyramid(input);
    }
    /*to print below out put
        1
       2 2
      3 3 3
     4 4 4 4
    5 5 5 5 5
   6 6 6 6 6 6
  7 7 7 7 7 7 7
 8 8 8 8 8 8 8 8
9 9 9 9 9 9 9 9 9
    */

    private  void createNumPyramid(int noOfRows){
        int rowCount =1;
        for (int i = noOfRows; i > 0; i--) {

            for (int j = 1; j < i ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= rowCount ; j++) {
                System.out.print(rowCount+" ");
            }
           rowCount++;
            System.out.println();
        }
        
        
    }


     /*to print below out put
        1
       1 2
      1 2 3
     1 2 3 4
    1 2 3 4 5
   1 2 3 4 5 6
  1 2 3 4 5 6 7
 1 2 3 4 5 6 7 8
1 2 3 4 5 6 7 8 9
    */

    private  void createNumSeQPyramid(int noOfRows){
        int rowCount =1;
        for (int i = noOfRows; i > 0; i--) {

            for (int j = 1; j < i ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= rowCount ; j++) {
                System.out.print(j+" ");
            }
            rowCount++;
            System.out.println();
        }


    }

    /*
                 1
               1 2 1
             1 2 3 2 1
           1 2 3 4 3 2 1
         1 2 3 4 5 4 3 2 1
       1 2 3 4 5 6 5 4 3 2 1
     1 2 3 4 5 6 7 6 5 4 3 2 1
   1 2 3 4 5 6 7 8 7 6 5 4 3 2 1
 1 2 3 4 5 6 7 8 9 8 7 6 5 4 3 2 1
    */
    private  void createNumSeqAndminPyramid(int noOfRows){
        int rowCount =1;
        for (int i = noOfRows; i > 0; i--) {

            for (int j = 1; j < i*2 ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= rowCount ; j++) {
                System.out.print(j+" ");
            }
            for (int j = rowCount-1; j >= 1 ; j--) {
                System.out.print(j+" ");
            }
            rowCount++;
            System.out.println();
        }


    }


    /*
Here Is Your Pyramid
1 2 3 4 5 6 7 8 9 8 7 6 5 4 3 2 1
  1 2 3 4 5 6 7 8 7 6 5 4 3 2 1
    1 2 3 4 5 6 7 6 5 4 3 2 1
      1 2 3 4 5 6 5 4 3 2 1
        1 2 3 4 5 4 3 2 1
          1 2 3 4 3 2 1
            1 2 3 2 1
              1 2 1
                1
   */
    private  void createNumSeqAndAcsPyramid(int noOfRows){
        int rowCount =noOfRows;
        for (int i = 1; i <= noOfRows; i++) {

            for (int j = 1; j < i*2 ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= rowCount ; j++) {
                System.out.print(j+" ");
            }
            for (int j = rowCount-1; j >= 1 ; j--) {
                System.out.print(j+" ");
            }
            rowCount--;
            System.out.println();
        }


    }


    /*
                  9
                8 9 8
              7 8 9 8 7
            6 7 8 9 8 7 6
          5 6 7 8 9 8 7 6 5
        4 5 6 7 8 9 8 7 6 5 4
      3 4 5 6 7 8 9 8 7 6 5 4 3
    2 3 4 5 6 7 8 9 8 7 6 5 4 3 2
  1 2 3 4 5 6 7 8 9 8 7 6 5 4 3 2 1
*/
    private  void createNumAndAcsPyramid(int noOfRows){
        int rowCount =noOfRows;
       /* for (int i = noOfRows; i >0; i--) {

            for (int j = 1; j <= i*2 ; j++) {
                System.out.print(" ");
            }
            for (int j = rowCount; j <= noOfRows ; j++) {
                System.out.print(j+" ");
            }
            for (int j = noOfRows-1;  rowCount<= j ; j--) {
                System.out.print(j+" ");
            }
            rowCount--;
            System.out.println();
        }*/

        for (int i = noOfRows; i >= 1; i--)
        {
            //Printing i*2 spaces at the beginning of each row

            for (int j = 1; j <= i*2; j++)
            {
                System.out.print(" ");
            }

            //Printing j where j value will be from i to noOfRows

            for (int j = i; j <= noOfRows; j++)
            {
                System.out.print(j+" ");
            }

            //Printing j where j value will be from noOfRows-1 to i

            for (int j = noOfRows-1; j >= i; j--)
            {
                System.out.print(j+" ");
            }

            System.out.println();

            //Incrementing the rowCount

            //rowCount++;
        }


    }



}

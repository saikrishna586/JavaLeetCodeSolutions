package com.javapractice.arrays;

import java.util.Arrays;

public class PairsOfNumbersInArraySum {
    public static void main(String[] args) {

        sumWith2Loops(new int[] {4, 6, 5, -10, 8, 5, 20}, 10);
        sumWith2Loops(new int[] {4, -5, 9, 11, 25, 13, 12, 8}, 20);
        sumWith2Loops(new int[] {12, 13, 40, 15, 8, 10, -15}, 25);
        sumWith2Loops(new int[] {12, 23, 125, 41, -75, 38, 27, 11}, 50);
        System.out.println("   NLog ");
        sumWithoNlogN(new int[] {4, 6, 5, -10, 8, 5, 20}, 10);
        sumWithoNlogN(new int[] {4, -5, 9, 11, 25, 13, 12, 8}, 20);
        sumWithoNlogN(new int[] {12, 13, 40, 15, 8, 10, -15}, 25);
        sumWithoNlogN(new int[] {12, 23, 125, 41, -75, 38, 27, 11}, 50);

    }

    //With complexity of 0(n^2), performance issue.
    private static void sumWith2Loops(int[] numArray, int sum){
        System.out.println("   ");
        for (int i = 0; i < numArray.length; i++) {
            for (int j = 1; j < numArray.length; j++) {
                if (numArray[i]+numArray[j]==sum) {
                    System.out.println("Sum of the "+numArray[i]+ "  "+numArray[j]+ "  "+sum);
                }
            }
        }

    }

    //with Better complexity o(nlogn)
    private static void sumWithoNlogN(int[] numArray, int sum){
        System.out.println("   ");
        Arrays.sort(numArray);
        System.out.println(" Sorted Array   "+numArray);
        int i=0;
        int j=numArray.length-1;
        while(i<j){
            if (numArray[i]+numArray[j] ==sum){
                System.out.println("Sum of the "+numArray[i]+ "  "+numArray[j]+ "  "+sum);
                i++;
                j--;
            } else if (numArray[i]+numArray[j] >sum) {
                j--;
            }else if (numArray[i]+numArray[j] <sum) {
                i++;
            }
        }
    }
}

package com.javapractice.num;

public class SecondLargestNum {
    public static void main(String[] args) {

        //findSecondLargestNum(new int[] {45, 51, 28, 75, 49, 42});
        //findSecondLargestNum(new int[] {985, 521, 975, 831, 479, 861});
        findSecondLargestNum(new int[] {9459, 9575, 5692, 1305, 1942, 9012});
        //findSecondLargestNum(new int[] {47498, 14526, 74562, 42681, 75283, 45796});
    }
    public static void findSecondLargestNum(int[] numsArray ){

        int firstLargest =0;
        int secondLargest=0;
        if (numsArray[0]>numsArray[1]){
            firstLargest = numsArray[0];
            secondLargest=numsArray[1];
        }
        else{
            firstLargest = numsArray[1];
            secondLargest=numsArray[0];
        }

        for (int i = 2; i < numsArray.length; i++) {

            if (numsArray[i]>firstLargest){
                secondLargest=firstLargest;
                firstLargest = numsArray[i];

            } else if (numsArray[i]>secondLargest && numsArray[i]<firstLargest) {
                secondLargest=numsArray[i];
            }

        }

        System.out.println("Second largest number : "+secondLargest);

    }
}

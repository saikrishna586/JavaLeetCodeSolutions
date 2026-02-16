package com.javapractice.arrays;

public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,3,4,5,6,7,9,10,11};

        int lastNumber = nums[nums.length-1];
        System.out.println("lastNumber : "+lastNumber);
        int sum = lastNumber*(lastNumber+1)/2;
        System.out.println("sum : "+sum);
        int total=0;
        for (int i = 0; i < nums.length; i++) {
            total+=nums[i];
        }
        System.out.println("total : "+total);
        int missingNumber= sum-total;
        System.out.println("missing number: "+missingNumber);
    }
}

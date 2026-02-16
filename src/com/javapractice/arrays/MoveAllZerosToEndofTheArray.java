package com.javapractice.arrays;

public class MoveAllZerosToEndofTheArray {
    public static void main(String[] args) {
        int[] nums = new int[]{1,2,0,3,8,0,5,6,0,4};
        int length= nums.length;
        int[] modNumArray = new int[length];
        int count=0;
        for (int i = 0; i < length; i++) {
            if(nums[i]>0) {
                modNumArray[count++] = nums[i];
                System.out.print(nums[i]);
            }
        }
        while(count<length){
            modNumArray[count++]=0;
            System.out.print("0");

        }

    }
}

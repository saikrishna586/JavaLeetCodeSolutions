package com.javapractice.num;

public class ArmstrongNumber {
    public static void main(String[] args) {

        isArmstrongNumber(153);
        isArmstrongNumber(371);
        isArmstrongNumber(9474);
        isArmstrongNumber(54748);
        isArmstrongNumber(407);
        isArmstrongNumber(1674);

    }

    private static void isArmstrongNumber(int num){

        int copyNumber = num;
        int sum =0;
        int digits = String.valueOf(num).length();

        while(copyNumber!=0){

            int lastDigit = copyNumber%10;
            int sumOfPowerdigits =1;
            for (int i = 0; i < digits; i++) {
                sumOfPowerdigits = sumOfPowerdigits*lastDigit;
            }
            sum+=sumOfPowerdigits;
            copyNumber/=10;

        }
        if (sum==num){
            System.out.println(num+ " is Armstrong Number ");
        }
        else{
            System.out.println(num+ " is not Armstrong Number ");
        }

    }

}

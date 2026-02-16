package com.javapractice.num;

public class SumOfAllDigitsOfANumber {
    public static void main(String[] args) {
      sumofDigits(7856);
        sumofDigits(178562);
    }

    private static void sumofDigits(int num){

        int sum =0;
        while(num>0){
            int lastDigit = num%10;
            sum+=lastDigit;
            num/=10;
        }

        System.out.println(" Sum of all digits:  "+ sum);

    }
}

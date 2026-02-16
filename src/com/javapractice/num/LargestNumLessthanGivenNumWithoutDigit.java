package com.javapractice.num;

public class LargestNumLessthanGivenNumWithoutDigit {
    public static void main(String[] args) {

        lessthanNumber(123,2);
        lessthanNumber(4582,5);
        lessthanNumber(98512,5);
        lessthanNumber(548624,8);
        lessthanNumber(304586,0);
    }

    private static void lessthanNumber(int num, int digit){

         String digitChar = Integer.toString(digit);
         int lessNum=0;
        for (int i = num; i > 0; i--) {
            if (!Integer.toString(i).contains(digitChar)){
                System.out.println(" the less Numer : "+i);
                break;
            }
        }
    }
}

package com.javapractice.string;

import java.util.Scanner;

public class ReverseString {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Enter Input stream: ");
        String input = scanner.nextLine();
        ReverseString reverseString = new ReverseString();
        String reversedString = reverseString.reveserString(input);
        System.out.println("reversedString:  "+reversedString);
    }

    /*// Using StringBuilder
    private String reveserString(String input){
        int len = input.length();
        StringBuilder sb = new StringBuilder();
        for (int i = len-1; i >= 0; i--) {
            sb.append(input.charAt(i));

        }

        return sb.toString();

    }*/

    //using toCharArray conversion
    /*private String reveserString(String input){
        char[] len = input.toCharArray();
        //char[] reverseArray = new char[len];
        StringBuilder sb = new StringBuilder();
        int j =0;
        for (int i = len.length-1; i >= 0; i--) {
            sb.append(input.charAt(i));
            //reverseArray[j]=input.charAt(i);
        }
        return sb.toString();
    }*/

    private String reveserString(String input){
        if (null==input||input.isEmpty()){
            return input;
        }
        return reveserString(input.substring(1))+input.charAt(0);
    }


}

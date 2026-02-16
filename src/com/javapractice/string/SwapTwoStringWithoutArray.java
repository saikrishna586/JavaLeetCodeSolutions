package com.javapractice.string;

public class SwapTwoStringWithoutArray {
    public static void main(String[] args) {
        String str1 = "first";
        String str2 = "second";

        /*
        // using string split and array
        str1+=" "+str2;
        str2=str1.split(" ")[0];
        str1 =str1.split(" ")[1];*/

        // using only string
        str1+=str2;
        str2=str1.substring(0,str1.length()-str2.length());
        str1=str1.substring(str2.length());

        System.out.println(" str1 "+ str1 +" and str2 "+str2);

    }
}

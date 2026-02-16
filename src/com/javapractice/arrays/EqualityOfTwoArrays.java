package com.javapractice.arrays;

import java.util.Arrays;

public class EqualityOfTwoArrays {

    public static void main(String[] args) {
        int[] arrayOne = {2, 5, 1, 7, 4};

        int[] arrayTwo = {2, 5, 1, 7, 4};

        boolean euqalTo = true;

        if(arrayOne.length == arrayTwo.length){
            for (int i = 0; i < arrayOne.length; i++) {
                if (arrayOne[i] != arrayTwo[i]){
                    euqalTo =false;
                    break;
                }
            }

        }else
            euqalTo = false;

        if(euqalTo){
            System.out.println(" 2 arrays are equal");
        }
        else{
            System.out.println(" 2 arrays are not equal");
        }


        String[] s1 = {"java", "j2ee", "struts", "hibernate"};

        String[] s2 = {"jsp", "spring", "jdbc", "hibernate"};

        String[] s3 = {"java", "j2ee", "struts", "hibernate"};

        System.out.println(" S1 and S2 are Equal "+ Arrays.equals(s1,s2));
        System.out.println(" S1 and S3 are Equal "+ Arrays.equals(s1,s3));

        String[] s4 = {"java", "swings", "j2ee", "struts", "jsp", "hibernate"};

        String[] s5 = {"java", "struts", "j2ee", "hibernate", "swings", "jsp"};
        System.out.println("Before sort  S4 and S5 are Equal "+ Arrays.equals(s4,s5));
        Arrays.sort(s4);
        Arrays.sort(s5);
        System.out.println("after  sort  S4 and S5 are Equal "+ Arrays.equals(s4,s5));


        String[][] s6 = { {"java", "swings", "j2ee" }, { "struts", "jsp", "hibernate"} };

        String[][] s7 = { {"java", "swings", "j2ee" }, { "struts", "jsp", "hibernate"} };

        System.out.println(Arrays.deepEquals(s6, s7));     //Output : true

        System.out.println(Arrays.equals(s6, s7));   // false


    }

}

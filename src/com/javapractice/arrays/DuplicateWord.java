package com.javapractice.arrays;

public class DuplicateWord {

    public static void main(String[] args) {
        String sentence = " Big cheese burger chicken cheese burger crispy spicy chicken burger";

        String[] strArrays = sentence.split(" ");
        for (int i = 0; i < strArrays.length; i++) {
            int count =0;
            for (int j = i+1; j < strArrays.length; j++) {
                if (!strArrays[i].equals("0")&&strArrays[i].equals(strArrays[j])) {
                    count++;
                    strArrays[j]="0";
                }

            }
            if (count>0)
                System.out.println(strArrays[i]);

        }

    }
}

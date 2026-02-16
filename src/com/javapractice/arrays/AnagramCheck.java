package com.javapractice.arrays;

import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {

        isAnagram("Mother In Law", "Hitler Woman");

        isAnagram("keEp", "peeK");

        isAnagram("SiLeNt CAT", "LisTen AcT");

        isAnagram("Debit Card", "Bad Credit");

        isAnagram("School MASTER", "The ClassROOM");

        isAnagram("DORMITORY", "Dirty Room");

        isAnagram("ASTRONOMERS", "NO MORE STARS");

        isAnagram("Toss", "Shot");

        isAnagram("joy", "enjoy");

    }

    private static void isAnagram(String s1, String s2){

        if(s1.length() == s2.length()){
            s1 = s1.replace("\\s+","").toLowerCase();
            s2 = s2.replace("\\s+","").toLowerCase();
            char[] s1Char = s1.toCharArray();
            char[] s2Char = s2.toCharArray();
            Arrays.sort(s1Char);
            Arrays.sort(s2Char);

            boolean isAnagram = Arrays.equals(s1Char,s2Char);
            System.out.println(s1 +" , "+ s2 +  "  : 2 strings are anagram "+isAnagram);
        }
        else
            System.out.println(s1 +" , "+ s2 +  "  :  2 strings are anagram false");
    }
}

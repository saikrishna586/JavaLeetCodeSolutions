package com.javapractice.string;

import java.util.HashMap;
import java.util.Set;

public class DuplicateCharactersInString {
    public static void main(String[] args) {

        dupcharsinInstring("VenkataKrishna123123321");

    }

    private static void dupcharsinInstring(String input){

        HashMap<Character,Integer> map = new HashMap<Character, Integer>();
        char[] chars = input.toCharArray();
        for (char ch : chars){
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else
                map.put(ch,1);
        }

        Set<Character> charSet = map.keySet();
        //charSet.stream().forEach( ch -> System.out.println(ch+" "+map.get(ch)));
        map.forEach((k,v)-> System.out.println(k+" "+v));

    }
}

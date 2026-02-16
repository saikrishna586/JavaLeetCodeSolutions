package com.javapractice.arrays;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicatesInAnArray {
    public static void main(String[] args) {
        int[] intArray = {122,132,145,456,122,132,456,122};
        //dupliactesInArrayBruteForce(intArray);
        dupliactesInArrayHashMap(intArray);
        //findDuplicatesUsingJava8(intArray);
        //findDuplicateUsingSet(intArray);

    }

    // Brute Force
    static void dupliactesInArrayBruteForce(int[] intArray){
        for (int i = 0; i < intArray.length; i++) {
            for (int j = i+1; j < intArray.length; j++) {

                if (intArray[i]==intArray[j]){
                    System.out.println("Duplicate element "+intArray[j]);
                    break;
                }

            }

        }
    }

    //HashMap

    static void dupliactesInArrayHashMap(int[] intArray){

        Map<Integer,Integer> map = new HashMap<>();

        Map<Integer,Integer> map1 = new HashMap<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < intArray.length; i++) {

            Integer retvalue = map1.putIfAbsent(intArray[i],map1.get(intArray[i])==null ? 1 : map1.get(intArray[i])+1);
            System.out.print(retvalue +" ");

            if(null!=retvalue && retvalue>=1){
                set.add(intArray[i]);
            }

            if(map.get(intArray[i])==null){

                map.put(intArray[i],1);
            }
            else{
                map.put(intArray[i],map.get(intArray[i])+1);
            }

        }
        System.out.print("set duplicate    "+set);
        Set<Map.Entry<Integer,Integer>> entrySet = map.entrySet().stream().filter((a)->a.getValue()>1).collect(Collectors.toSet());

        for (Map.Entry<Integer,Integer> entyr : entrySet ){

            System.out.println("duplicate "+entyr.getKey() );
        }

        /*Set<Map.Entry<Integer,Integer>> entrySet = map.entrySet();

        for (Map.Entry<Integer,Integer> entyr : entrySet ){
            if (entyr.getValue()>1)
                System.out.println("duplicate "+entyr.getKey() );
        }*/
    }

    private static void findDuplicatesUsingJava8(int[] inputArray)
    {
        Set<Integer> uniqueElements = new HashSet<>();

        Set<Integer> duplicateElements =  Arrays.stream(inputArray)
                .filter(i -> !uniqueElements.add(i))
                .boxed()
                .collect(Collectors.toSet());

        System.out.println(duplicateElements);
    }

    private static void findDuplicateUsingSet(int[] inputArrya){

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < inputArrya.length; i++) {
            if(!set.add(inputArrya[i])){
                System.out.println("Duplicate Number with Set : "+ inputArrya[i]);
            }
        }

    }

}

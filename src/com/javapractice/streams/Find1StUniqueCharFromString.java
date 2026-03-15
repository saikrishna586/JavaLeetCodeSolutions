package src.com.javapractice.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find1StUniqueCharFromString {

    public static void main(String[] args) {
        String input = "abcdefabcefghkyy";
        // Approach 1 with LinkedHashMap
       // getUniqueCharWithLinkedMap(input);

        // Approach 2 with asci code  (Best Approach )
       // getUniqueCharWithAsciiCode(input);

        // Approach 3 with java Stream  collections ( )
        getUniqueCharWithJavaStream(input);



    }

    static  void getUniqueCharWithLinkedMap(String input){

        Map<String, Integer> map = new LinkedHashMap<>();

        char[] inputChar = input.toCharArray();
        int lengthOfString = inputChar.length;
        for (int i = 0; i < lengthOfString; i++) {
            map.put(String.valueOf(inputChar[i]), map.getOrDefault(String.valueOf(inputChar[i]),0)+1);
        }
        Map.Entry<String,Integer> collect = map.entrySet().stream().filter(e -> e.getValue() == 1).findFirst().orElse(null);
        System.out.println("Key :  "+collect.getKey()+"  value  : "+collect.getValue());

        // 2nd way of implementation

        Map<Character, Integer> map1 = new LinkedHashMap<>();
        for ( char c : input.toCharArray()) {
            map1.put(c, map1.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character, Integer> entry : map1.entrySet()){
            if(entry.getValue()==1){
                System.out.println("key1 :  "+entry.getKey()+ "  value1 : "+entry.getValue());
                break;
            }
        }

    }

    // 2nd Approach:

    public static void  getUniqueCharWithAsciiCode(String input){

        int[] intArray = new int[252];

        for (char c : input.toCharArray()){
            intArray[c]++;
        }

        for (char ch : input.toCharArray()){
            if(intArray[ch]==1){
                System.out.println("2nd Approach and the Best approach with O(n) time comflexity ");
                System.out.println("getUniqueCharWithAsciiCode Key :  "+ch);
                break;
            }
        }
    }

    public static void getUniqueCharWithJavaStream(String input){
        Map<Character, Long> collect = input.chars().mapToObj(
                c -> (char) c).collect(
                Collectors.groupingBy(c -> c, Collectors.counting()));
        Map.Entry<Character, Long> objectLongEntry = collect.entrySet().stream().filter((e) -> e.getValue() == 1).findFirst().orElse(null);
        System.out.println("key   :  "+objectLongEntry.getKey());


        //Best Approach to get in same order use linkedHash map.
        Character result = input.chars().mapToObj(c -> (char) c)
                .collect(
                        Collectors.groupingBy(Function.identity(),      //c -> c, (Both does same thing usually we use Function.Identity in Stream)
                                LinkedHashMap::new,
                                Collectors.counting())
                ).entrySet().stream().filter(
                        e->e.getValue()==1
                ).
                map(e->e.getKey()).findFirst().orElse(null);
System.out.println("result   :   "+result);

    }
}
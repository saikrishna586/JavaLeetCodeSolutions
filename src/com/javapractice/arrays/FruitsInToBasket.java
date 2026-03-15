package src.com.javapractice.arrays;

import java.util.HashMap;
import java.util.Map;

public class FruitsInToBasket {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 1, 2,2,1,3,3,2};
        int maxFruitsCollect =  maxFruitsCollect(numbers);
        System.out.println(" maxFruitsCollect "+maxFruitsCollect);

    }

    static int maxFruitsCollect (int[] fruits){

        int left =0 ,maxFruitsCollected=0;
        Map<Integer,Integer> map = new HashMap<>();
        for (int right = 0; right < fruits.length; right++) {
            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);

            while (map.size() > 2) {
                map.put(fruits[left], map.get(fruits[left]) - 1);
                if (map.get(fruits[left]) == 0) {
                    map.remove(fruits[left]);
                }
                left++;


            }
            maxFruitsCollected = Math.max(maxFruitsCollected, right - left + 1);

        }
       return maxFruitsCollected;


    }
}

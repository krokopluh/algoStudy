package de.vlgo.mystudy.challenges;

import java.util.HashMap;
import java.util.Map;

public class MaxFrequencyElements {

    public static int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        int max = 0;
        for(int num : nums) {
            int curr = map.getOrDefault(num, 0) + 1;
            map.put(num, curr);
            max = Math.max(max, curr);
        }

        final int max1 = max;
        return Math.toIntExact(map.entrySet().stream().filter(i -> i.getValue() == max1).count())*max;
    }

    public static void main(String[] args) {
        System.out.println(maxFrequencyElements(new int[]{3,2,3,2,4}));
    }

}


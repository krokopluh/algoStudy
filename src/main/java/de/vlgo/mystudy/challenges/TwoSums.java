package de.vlgo.mystudy.challenges;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSums {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i <= nums.length; i++) {
            //int check = map.get(nums[i]);
            if (map.get(target-nums[i])!=null && map.get(target-nums[i])!=i) {
                return new int[]{i, map.get(target-nums[i])};
            }
        }

        return new int[]{-1, -1};

    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{3,2,4}, 6)));
    }

}


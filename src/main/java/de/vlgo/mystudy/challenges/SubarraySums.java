package de.vlgo.mystudy.challenges;

import java.util.HashMap;
import java.util.Map;

public class SubarraySums {

    public static int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> sumHitCount = new HashMap<>();

        sumHitCount.put(0, 1);

        int allElementsSum = 0;
        int foundSumsAmount = 0;

        for (int num : nums) {

            allElementsSum = allElementsSum + num;

            foundSumsAmount = foundSumsAmount + sumHitCount.getOrDefault(allElementsSum - k, 0);

            sumHitCount.put(
                    allElementsSum,
                    sumHitCount.getOrDefault(allElementsSum, 0) + 1
            );
        }

        return foundSumsAmount;
    }

    public static void main(String[] args) {
        //System.out.println(subarraySum(new int[]{1,2,3}, 3));
        //subarraySum(new int[]{1, 1, 1, 4, 3, 2, 2, 7, 7, 1, 6}, 7);
        testSubarraySum();
    }

    public static void testSubarraySum() {
        System.out.println("Running SubarraySum tests...");

        // Case 1: Simple case
        verify("Case 1: Simple case", subarraySum(new int[]{1, 1, 1}, 2), 2);

        // Case 2: Array with 1, 2, 3 and k=3
        verify("Case 2: 1,2,3 with k=3", subarraySum(new int[]{1, 2, 3}, 3), 2);

        // Case 3: Empty array
        verify("Case 3: Empty array", subarraySum(new int[]{}, 0), 0);

        // Case 4: Single element match
        verify("Case 4: Single element match", subarraySum(new int[]{5}, 5), 1);

        // Case 5: Single element no match
        verify("Case 5: Single element no match", subarraySum(new int[]{5}, 3), 0);

        // Case 6: Negative numbers
        verify("Case 6: Negative numbers", subarraySum(new int[]{1, -1, 0}, 0), 3);

        // Case 7: All elements are same
        verify("Case 7: All elements are same", subarraySum(new int[]{1, 1, 1, 1}, 1), 4);

        // Case 8: k = 0 with zeros
        verify("Case 8: k=0 with zeros", subarraySum(new int[]{0, 0, 0}, 0), 6);

        // Case 9: Large k
        verify("Case 9: Large k", subarraySum(new int[]{1, 2, 3}, 10), 0);

        System.out.println("All tests completed.");
    }

    private static void verify(String testName, int actual, int expected) {
        if (actual == expected) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName + ". Expected: " + expected + ", Actual: " + actual);
        }
    }

}

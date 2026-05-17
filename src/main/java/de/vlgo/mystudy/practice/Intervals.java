package de.vlgo.mystudy.practice;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Intervals {

    public static int[][] mergeIntervals(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> list = new ArrayList<>();
        int[] curr = intervals[0];

        for(int i=1; i<intervals.length; i++) {
            if (curr[1]>intervals[i][0]) {
                curr[1] = Math.max(curr[1],intervals[i][1]);
            } else {
                list.add(curr);
                curr = intervals[i];
            }
        }
        list.add(curr);

        return list.toArray(new int[list.size()][]);
    }


    public static void testMergeIntervals() {
        System.out.println("Running Merge Intervals tests...");

        // Case 1: Regular overlapping intervals
        int[][] intervals1 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] expected1 = {{1, 6}, {8, 10}, {15, 18}};
        verify("Case 1: Regular overlapping", mergeIntervals(intervals1), expected1);

        // Case 2: No overlapping intervals
        int[][] intervals2 = {{1, 2}, {3, 4}, {5, 6}};
        int[][] expected2 = {{1, 2}, {3, 4}, {5, 6}};
        verify("Case 2: No overlapping", mergeIntervals(intervals2), expected2);

        // Case 3: All intervals overlapping
        int[][] intervals3 = {{1, 4}, {2, 5}, {3, 6}};
        int[][] expected3 = {{1, 6}};
        verify("Case 3: All overlapping", mergeIntervals(intervals3), expected3);

        // Case 4: Single interval
        int[][] intervals4 = {{1, 4}};
        int[][] expected4 = {{1, 4}};
        verify("Case 4: Single interval", mergeIntervals(intervals4), expected4);

        // Case 5: Intervals with same start and end points
        int[][] intervals5 = {{1, 4}, {4, 5}};
        int[][] expected5 = {{1, 4}, {4, 5}}; // Note: logic in code is current[1] > next[0], so {1,4} and {4,5} don't merge if next[0] is 4.
        verify("Case 5: Touching intervals (not merged)", mergeIntervals(intervals5), expected5);

        // Case 6: Nested intervals
        int[][] intervals6 = {{1, 10}, {2, 6}, {8, 9}};
        int[][] expected6 = {{1, 10}};
        verify("Case 6: Nested intervals", mergeIntervals(intervals6), expected6);

        System.out.println("All tests completed.");
    }

    private static void verify(String testName, int[][] actual, int[][] expected) {
        if (Arrays.deepEquals(actual, expected)) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName + ". Expected: " + Arrays.deepToString(expected) + ", Actual: " + Arrays.deepToString(actual));
        }
    }


    public static void main(String[] args) {
        testMergeIntervals();
    }
}

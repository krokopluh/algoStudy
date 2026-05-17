package de.vlgo.mystudy.practice;

public class BinarySearch {

    public static int binarySearch(int[] arr, int target) {

        return -1; // target not found
    }

    public static void testBinarySearch() {
        System.out.println("Running Binary Search tests...");

        // Case 1: Target in the middle
        int[] arr1 = {1, 3, 5, 7, 9, 11, 13};
        verify("Case 1: Target in middle", binarySearch(arr1, 7), 3);

        // Case 2: Target at the beginning
        verify("Case 2: Target at beginning", binarySearch(arr1, 1), 0);

        // Case 3: Target at the end
        verify("Case 3: Target at end", binarySearch(arr1, 13), 6);

        // Case 4: Target not present (less than min)
        verify("Case 4: Target less than min", binarySearch(arr1, 0), -1);

        // Case 5: Target not present (greater than max)
        verify("Case 5: Target greater than max", binarySearch(arr1, 15), -1);

        // Case 6: Target not present (in between)
        verify("Case 6: Target in between", binarySearch(arr1, 4), -1);

        // Case 7: Empty array
        int[] arr7 = {};
        verify("Case 7: Empty array", binarySearch(arr7, 5), -1);

        // Case 8: Single element (found)
        int[] arr8 = {5};
        verify("Case 8: Single element found", binarySearch(arr8, 5), 0);

        // Case 9: Single element (not found)
        verify("Case 9: Single element not found", binarySearch(arr8, 3), -1);

        // Case 10: Null array
        verify("Case 10: Null array", binarySearch(null, 5), -1);

        // Case 11: Even number of elements
        int[] arr11 = {1, 2, 3, 4};
        verify("Case 11: Even number of elements (found)", binarySearch(arr11, 2), 1);
        verify("Case 11b: Even number of elements (found)", binarySearch(arr11, 3), 2);

        System.out.println("All tests completed.");
    }

    private static void verify(String testName, int actual, int expected) {
        if (actual == expected) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName + ". Expected: " + expected + ", Actual: " + actual);
        }
    }

    public static void main(String[] args) {
        testBinarySearch();
    }
}

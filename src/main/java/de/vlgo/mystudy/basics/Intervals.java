package de.vlgo.mystudy.basics;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Intervals {

    public static int[][] mergeIntervals(int[][] intervals) {

        //Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();
        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if (current[1] > next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                result.add(current);
                current = next;
            }
        }
        result.add(current);

        return result.toArray(new int[result.size()][2]);
    }

    public static int[][] insertIntervalThroughMerge(int[][] intervals, int[] ins) {

        int[][] allInt = new int[intervals.length + 1][];
        allInt[0] = ins;
        for (int i = 0; i < intervals.length; i++) {
            allInt[i + 1] = intervals[i];
        }

        Arrays.sort(allInt, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        int[] current = allInt[0];
        for (int i = 1; i < allInt.length; i++) {
            var next = allInt[i];
            if (current[1] >= next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                result.add(current);
                current = next;
            }
        }
        result.add(current);

        return result.toArray(new int[result.size()][2]);
    }

    public static boolean isOverlapExists(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        for (int i = 0; i < intervals.length - 1; i++) {
            if (intervals[i][1] > intervals[i + 1][0]) {
                return true;
            }
        }
        return false;
    }

    public static int[][] cleanFromOverlaps(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int count = 0;
        int end = intervals[0][1];
        var noOverlaps = new ArrayList<int[]>();
        noOverlaps.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < end) {
                count++;
            } else {
                end = intervals[i][1];
                noOverlaps.add(intervals[i]);
            }
        }

        return noOverlaps.toArray(new int[noOverlaps.size()][]);
    }

    public static List<int[]> employeeFreeTime(List<List<int[]>> schedule) {

        List<int[]> all = new ArrayList<>();

        for (List<int[]> employee : schedule) {
            all.addAll(employee);
        }

        all.sort(Comparator.comparingInt(a -> a[0]));

        List<int[]> free = new ArrayList<>();

        int[] current = all.get(0);

        for (int i = 1; i < all.size(); i++) {

            int[] next = all.get(i);

            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            } else {

                free.add(new int[]{
                        current[1],
                        next[0]
                });

                current = next;
            }
        }

        return free;
    }

    public static int minMeetingRooms(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int[] interval : intervals) {

            // reuse room
            if (!heap.isEmpty() && heap.peek() <= interval[0]) {
                heap.poll();
            }

            heap.offer(interval[1]);
        }

        return heap.size();
    }


    public static void main(String[] args) {

//        int[][] intervalsToMerge = {
//                {-1, 2},
//                {3, 7},
//                {3, 12},
//                {4, 4},
//                {13, 21}
//        };
//
//        System.out.println(Arrays.deepToString(mergeIntervals(intervalsToMerge)));

//        int[][] intervalsToInsert = {
//                {-1, 2},
//                {3, 5},
//                {6, 7},
//                {8, 10}
//        };
//
//        int[] ins = {4, 8};
//
//        System.out.println(Arrays.deepToString(insertIntervalThroughMerge(intervalsToInsert, ins)));

//        int[][] intervalsWithOverlap = {
//                {0, 30},
//                {5, 10},
//                {15, 20}
//        };
//        System.out.println(isOverlapExists(intervalsWithOverlap));

//        int[][] intervToCleanFromOverlaps = {
//                {1,3},
//                {3,5},
//                {6,8},
//                {2,4},
//                {10,20},
//                {15, 21}
//        };
//
//        System.out.println(Arrays.deepToString(cleanFromOverlaps(intervToCleanFromOverlaps)));

//        var schedule = List.of(
//                List.of(new int[]{1, 2}, new int[]{5, 6}),
//                List.of(new int[]{1, 3}),
//                List.of(new int[]{4, 10})
//        );
//        var freeTimes = employeeFreeTime(schedule);
//        freeTimes.forEach(it -> {
//                    System.out.println(Arrays.toString(it));
//                }
//        );

        int[][] meetingRoomsIntervals = new int[][]{
                {0,30},
                {5,10},
                {15,20}
        };

        System.out.println(minMeetingRooms(meetingRoomsIntervals));

    }

}

package de.vlgo.mystudy.challenges;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class MaxSlidingWindow {

    public static int[] maxSlidingWindow(int[] nums, int k) {

        List<Integer> list = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());


        for(int i=0; i<nums.length;i++) {
            if (i>k-1 && i%k==0) {
                list.add(pq.poll());
                pq = new PriorityQueue<>(Comparator.reverseOrder());
            }
            pq.add(nums[i]);
        }

        return list.stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }

    public static void main(String[] args) {
        System.out.println("" + maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3));
    }
}

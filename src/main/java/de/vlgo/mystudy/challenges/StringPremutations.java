package de.vlgo.mystudy.challenges;

import java.util.Arrays;

public class StringPremutations {

    public static boolean checkInclusion(String s1, String s2) {

        int right = s2.length();
        char[] s1Arr = s1.toCharArray();
        Arrays.sort(s1Arr);
        int step = s1.length();
        for (int i = 0; i<=right-step; i++) {
            var subArr = s2.substring(i,i+step).toCharArray();
            Arrays.sort(subArr);
            if (Arrays.equals(subArr, s1Arr)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(checkInclusion("adc", "dcda"));
    }
}

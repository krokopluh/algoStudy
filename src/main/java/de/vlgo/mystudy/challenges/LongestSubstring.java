package de.vlgo.mystudy.challenges;

import java.util.HashMap;

public class LongestSubstring {

    public static int lengthOfLongestSubstring(String s) {

        HashMap<Character, Integer> posMap = new HashMap<>();
        int length = 0;
        int maxLength = 0;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            if (posMap.containsKey(s.charAt(i))) {
                length = i - start;
                start = Math.max(posMap.get(s.charAt(i))+1, start);
                maxLength = Math.max(length, maxLength);
            }
            posMap.put(s.charAt(i), i);
        }
        length = s.length() - start;
        maxLength = Math.max(length, maxLength);

        return maxLength;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abba"));
    }
}

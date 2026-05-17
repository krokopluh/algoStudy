package de.vlgo.mystudy.challenges;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GroupAnagrams {

    public static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;

        char[] aArray = a.toCharArray();
        char[] bArray = b.toCharArray();
        Arrays.sort(aArray);
        Arrays.sort(bArray);
        return Arrays.equals(aArray, bArray);
    }

    public static List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> rlist = new ArrayList<>();
        for (String str : strs) {

            if (rlist.isEmpty()) {
                List<String> l = new ArrayList<>();
                l.add(str);
                rlist.add(l);
                continue;
            }

            boolean found = false;
            for(List<String> l : rlist) {
                if (isAnagram(l.getFirst(), str)) {
                    l.add(str);
                    found = true;
                    break;
                }
            }
            if (!found) {
                List<String> l = new ArrayList<>();
                l.add(str);
                rlist.add(l);
            }
        }

        return rlist;
    }

    public static void main(String[] args) {
        System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }

}


package de.vlgo.mystudy.basics;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StringsAlg {

    public static boolean isAnagram(String s1, String s2) {

        char[] carr = s1.toCharArray();
        var list = Arrays.asList(carr);
        list.reversed();
        list.toArray();
        list.stream().sorted();

        for (int i = 0; i< s2.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return false;
    }

    public static void main(String[] args) {


        System.out.printf(isAnagram("letter", "etertl") + "");
    }
}
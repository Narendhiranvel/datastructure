package string;

//https://leetcode.com/problems/valid-anagram/description/

import java.util.Arrays;

public class ValidAnagramOp2 {

    static class Solution {

        public boolean isAnagram(String s, String t) {

            if (s.length() != t.length()) {
                return false;
            }

            int[] sCharCount = new int[26];
            int[] tCharCount = new int[26];

            // Count character frequencies in both strings
            for (int i = 0; i < s.length(); i++) {

                int sCh = s.charAt(i);
                int tCh = t.charAt(i);

                sCharCount[sCh - 'a']++;
                tCharCount[tCh - 'a']++;
            }

            // Compare character frequency arrays
            if (Arrays.equals(sCharCount, tCharCount)) {
                return true;
            }

            return false;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "anagram";
        String t = "nagaram";

        boolean result = solution.isAnagram(s, t);

        System.out.println("Are the strings anagrams? " + result);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

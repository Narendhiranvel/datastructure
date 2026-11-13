package slidingWindow;

//https://leetcode.com/problems/longest-substring-without-repeating-characters/description/

import java.util.HashSet;

public class LongestSubStringWithoutRepeatingCharSet {

    static class Solution {

        public int lengthOfLongestSubstring(String s) {

            int n = s.length();
            int left = 0;
            int maxLength = 0;

            HashSet<Character> windowSet = new HashSet<>();

            for (int right = 0; right < n; right++) {

                char ch = s.charAt(right);

                // Remove characters until duplicate is eliminated
                while (windowSet.contains(ch)) {
                    windowSet.remove(s.charAt(left));
                    left++;
                }

                // Add current character to window
                windowSet.add(ch);

                // Update maximum substring length
                maxLength = Math.max(maxLength, windowSet.size());
            }

            return maxLength;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "!S``PW";

        int result = solution.lengthOfLongestSubstring(s);

        System.out.println("Longest substring length: " + result);
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(min(n, C))
// C = number of possible distinct characters

//The important part of your implementation is the while loop. Unlike using a single if, it guarantees that the current window contains no duplicates
//before updating maxLength. Both pointers only move forward, so even with a nested while loop, the algorithm remains O(n) average time, not O(n²).
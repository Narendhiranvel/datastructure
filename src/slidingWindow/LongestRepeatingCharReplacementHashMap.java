package slidingWindow;
//https://leetcode.com/problems/longest-repeating-character-replacement/description/

import java.util.HashMap;

public class LongestRepeatingCharReplacementHashMap {

    static class Solution {

        public int characterReplacement(String s, int k) {

            int n = s.length();
            int left = 0;
            int maxLen = 0;
            int maxFreq = 0;

            HashMap<Character, Integer> map = new HashMap<>();

            for (int right = 0; right < n; right++) {

                char ch = s.charAt(right);

                // Update frequency of incoming character
                map.put(ch, map.getOrDefault(ch, 0) + 1);

                // Track highest frequency encountered
                maxFreq = Math.max(maxFreq, map.get(ch));

                // Shrink window if replacements exceed k
                while ((right - left + 1) - maxFreq > k) {

                    char leftChar = s.charAt(left);

                    map.put(leftChar, map.get(leftChar) - 1);

                    if (map.get(leftChar) == 0) {
                        map.remove(leftChar);
                    }

                    left++;
                }

                // Update maximum window length
                maxLen = Math.max(maxLen, right - left + 1);
            }

            return maxLen;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "AABABBA";
        int k = 1;

        int result = solution.characterReplacement(s, k);

        System.out.println("Longest repeating character length: " + result);
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(min(n, C))
// C = number of possible distinct characters

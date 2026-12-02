package hashingFrequencyMapArray;

//https://leetcode.com/problems/first-unique-character-in-a-string/

import java.util.HashMap;
import java.util.Map;

public class FirstUniqueCharacterInString {

    static class Solution {

        public int firstUniqChar(String s) {

            int n = s.length();

            Map<Character, Integer> map = new HashMap<>();

            // Count character frequencies
            for (int i = 0; i < n; i++) {

                char ch = s.charAt(i);

                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }

            // Find the first non-repeating character
            for (int i = 0; i < n; i++) {

                char ch = s.charAt(i);

                if (map.get(ch) == 1) {
                    return i;
                }
            }

            return -1;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "loveleetcode";

        int result = solution.firstUniqChar(s);

        System.out.println("First unique character index: " + result);
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(1) for lowercase English letters
// General Space Complexity: O(min(n, C))
// C = Number of possible distinct characters

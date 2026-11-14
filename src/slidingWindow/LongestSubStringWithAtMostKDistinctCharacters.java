package slidingWindow;

import java.util.HashMap;
import java.util.HashSet;

/**
 * https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
 * <p>
 * LeetCode 340: Longest Substring with At Most K Distinct Characters (Medium)
 * <p>
 * Given a string s and an integer k, return the length of the longest
 * contiguous substring that contains at most k distinct characters.
 * Repeated occurrences of a character count as one distinct character.
 * Return the length, not the substring. If k is 0, the answer is 0.
 * <p>
 * Constraints:
 * 1 <= s.length() <= 50,000
 * 0 <= k <= 50
 * <p>
 * Example: s = "eceba", k = 2 -> 3 ("ece")
 * Example: s = "aa", k = 1 -> 2 ("aa")
 * Example: s = "ecaelliimme", k = 2 -> 4 ("llii" or "iimm")
 * "ecae" has 3 distinct characters; "elliimme" has 4, so neither qualifies.
 */

public class LongestSubStringWithAtMostKDistinctCharacters {

    static class Solution {
        public int lengthOfLongestSubstringKDistinct(String s, int k) {

            int n = s.length();
            int left = 0;

            int maxCount = 0;
            int distinctCount = 0;

            HashMap<Character, Integer> charMap = new HashMap<>();

            for (int right = 0; right < n; right++) {

                char ch = s.charAt(right);

                if (!charMap.containsKey(ch)) {
                    distinctCount++;
                }

                charMap.put(ch, charMap.getOrDefault(ch, 0) + 1);

                while (distinctCount > k) {

                    char leftChar = s.charAt(left);

                    charMap.put(leftChar, charMap.get(leftChar) - 1);

                    if (charMap.get(leftChar) == 0) {
                        charMap.remove(leftChar);
                        distinctCount--;
                    }

                    left++;
                }

                maxCount = Math.max(maxCount, right - left + 1);
            }

            return maxCount;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        check(solution, "eceba", 2, 3);
        check(solution, "aa", 1, 2);
        check(solution, "ecaelliimme", 2, 4);
        check(solution, "abc", 0, 0);
        check(solution, "aaaa", 2, 4);
        check(solution, "abc", 3, 3);
        check(solution, "abaccc", 2, 4); // "accc"
    }

    private static void check(Solution solution, String input, int k, int expected) {
        int actual = solution.lengthOfLongestSubstringKDistinct(input, k);
        System.out.printf("s=\"%s\", k=%d -> expected=%d, actual=%d [%s]%n",
                input, k, expected, actual, actual == expected ? "PASS" : "FAIL");
    }
}

//Time Complexity: O(n)
//Space Complexity: O(k + 1)

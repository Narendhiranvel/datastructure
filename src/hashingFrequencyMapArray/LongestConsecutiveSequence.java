package hashingFrequencyMapArray;

//https://leetcode.com/problems/longest-consecutive-sequence/description/

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    static class Solution {

        public int longestConsecutive(int[] nums) {

            Set<Integer> set = new HashSet<>();

            // Store all unique elements
            for (int num : nums) {
                set.add(num);
            }

            int maxLen = 0;

            for (Integer num : set) {

                // Check whether the number starts a sequence
                if (!set.contains(num - 1)) {

                    int currentLen = 1;
                    int rightNum = 1;

                    // Count consecutive elements
                    while (set.contains(num + rightNum)) {

                        currentLen++;
                        rightNum++;
                    }

                    // Update maximum sequence length
                    maxLen = Math.max(maxLen, currentLen);
                }
            }

            return maxLen;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {100, 4, 200, 1, 3, 2};

        int result = solution.longestConsecutive(nums);

        System.out.println("Longest consecutive sequence: " + result);
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(n)

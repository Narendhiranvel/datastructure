package hashingFrequencyMapArray;

//https://leetcode.com/problems/two-sum/description/

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class TwoSumLeetCode {

    static class Solution {

        public int[] twoSum(int[] nums, int target) {

            int[] result = new int[2];

            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < nums.length; i++) {

                // Calculate the required complement
                int complement = target - nums[i];

                // Check whether the complement already exists
                if (map.containsKey(complement)) {

                    result[0] = map.get(complement);
                    result[1] = i;

                    break;
                }

                // Store the current element and its index
                map.put(nums[i], i);
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = solution.twoSum(nums, target);

        System.out.println("Two Sum indices: " + Arrays.toString(result));
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(n)

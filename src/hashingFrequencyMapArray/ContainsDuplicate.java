package hashingFrequencyMapArray;

//https://leetcode.com/problems/contains-duplicate/description/

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    static class Solution {

        public boolean containsDuplicate(int[] nums) {

            Set<Integer> set = new HashSet<>();

            for (int num : nums) {

                // Check whether the element already exists
                if (set.contains(num)) {
                    return true;
                }

                // Add the element to the HashSet
                set.add(num);
            }

            return false;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {1, 2, 3, 1};

        boolean result = solution.containsDuplicate(nums);

        System.out.println("Contains duplicate: " + result);
    }
}

// Time Complexity: O(n) average
// Space Complexity: O(n)

package sortingProblems;

//https://leetcode.com/problems/sort-array-by-increasing-frequency/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortArrayByIncreasingFrequency {

    static class Solution {

        public int[] frequencySort(int[] nums) {

            Map<Integer, Integer> freqCountMap = new HashMap<>();

            // Calculate frequency of each element
            for (int num : nums) {

                freqCountMap.put(num,
                        freqCountMap.getOrDefault(num, 0) + 1);
            }

            // Convert HashMap entries into a List
            List<Map.Entry<Integer, Integer>> freqList =
                    new ArrayList<>(freqCountMap.entrySet());

            // Sort using a custom comparator
            freqList.sort((a, b) -> {

                // Equal frequency: sort by key descending
                if (a.getValue().equals(b.getValue())) {

                    return Integer.compare(b.getKey(), a.getKey());
                }

                // Sort by frequency ascending
                return Integer.compare(a.getValue(), b.getValue());
            });

            int i = 0, k = 0;

            // Reconstruct the original array
            while (i < freqList.size()) {

                int j = 0;

                while (j < freqList.get(i).getValue()) {

                    nums[k] = freqList.get(i).getKey();

                    j++;
                    k++;
                }

                i++;
            }

            return nums;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {1, 1, 2, 2, 2, 3};

        System.out.println("Original array: " + Arrays.toString(nums));

        int[] result = solution.frequencySort(nums);

        System.out.println("Sorted array: " + Arrays.toString(result));
    }
}

// Time Complexity: O(n + m log m) average
// Auxiliary Space Complexity: O(m)
// Additional Output Space Complexity: O(1)
// n = Total number of elements
// m = Number of distinct elements

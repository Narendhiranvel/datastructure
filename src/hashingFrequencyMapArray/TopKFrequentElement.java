package hashingFrequencyMapArray;

//https://leetcode.com/problems/top-k-frequent-elements/

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class TopKFrequentElement {

    static class Solution {

        public int[] topKFrequent(int[] nums, int k) {

            int n = nums.length;

            int[] result = new int[k];

            Map<Integer, Integer> freqCountMap = new HashMap<>();

            // Count the frequency of each element
            for (int num : nums) {

                freqCountMap.put(
                        num, freqCountMap.getOrDefault(num, 0) + 1
                );
            }

            // Convert HashMap entries into a List
            List<Map.Entry<Integer, Integer>> freqList =
                    new ArrayList<>(freqCountMap.entrySet());

            // Sort entries by frequency in descending order
            freqList.sort((a, b) -> b.getValue() - a.getValue());

            // Extract the top k frequent elements
            for (int i = 0; i < k; i++) {

                result[i] = freqList.get(i).getKey();
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;

        int[] result = solution.topKFrequent(nums, k);

        System.out.println(
                "Top K frequent elements: " + Arrays.toString(result)
        );
    }
}

// Time Complexity: O(n + m log m) average
// Worst-case bound: O(n log n)
// Auxiliary Space Complexity: O(m)
// Output Space Complexity: O(k)
// n = Total number of elements
// m = Number of distinct elements

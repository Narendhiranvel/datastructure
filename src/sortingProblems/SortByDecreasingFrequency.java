package sortingProblems;

//https://www.geeksforgeeks.org/problems/sorting-elements-of-an-array-by-frequency-1587115621/1

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;

public class SortByDecreasingFrequency {

    static class Solution {

        public ArrayList<Integer> sortByFreq(int[] arr) {

            Map<Integer, Integer> freqCountMap = new HashMap<>();

            // Calculate frequency of each element
            for (int num : arr) {

                freqCountMap.put(num,
                        freqCountMap.getOrDefault(num, 0) + 1);
            }

            // Convert HashMap entries into a List
            List<Map.Entry<Integer, Integer>> freqList =
                    new ArrayList<>(freqCountMap.entrySet());

            // Sort using a custom comparator
            freqList.sort((a, b) -> {

                // If frequencies are equal, sort by key ascending
                if (a.getValue().equals(b.getValue())) {

                    return Integer.compare(a.getKey(), b.getKey());
                }

                // Otherwise, sort by frequency descending
                return Integer.compare(b.getValue(), a.getValue());
            });

            ArrayList<Integer> result = new ArrayList<>();

            // Reconstruct the array based on sorted frequencies
            for (int i = 0; i < freqList.size(); i++) {

                int j = 0;

                while (j < freqList.get(i).getValue()) {

                    result.add(freqList.get(i).getKey());
                    j++;
                }
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] arr = {4, 6, 9, 19, 2, 16, 13, 11,
                16, 17, 16, 8, 12, 16, 12, 18};

        ArrayList<Integer> result = solution.sortByFreq(arr);

        System.out.println("Original array: " + Arrays.toString(arr));

        System.out.println("Sorted by frequency: " + result);
    }
}

// Time Complexity: O(n + m log m) average
// Worst-case distinct-element scenario: O(n log n)
// Auxiliary Space Complexity: O(m)
// Output Space Complexity: O(n)
// n = Total number of elements
// m = Number of distinct elements

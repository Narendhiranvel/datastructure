package intervals;

//https://leetcode.com/problems/merge-intervals/description/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    static class Solution {

        public int[][] merge(int[][] intervals) {

            // Handle empty input
            if (intervals.length == 0)
                return new int[0][];

            // Sort intervals by starting position
            Arrays.sort(intervals,
                    (a, b) -> Integer.compare(a[0], b[0]));

            List<int[]> result = new ArrayList<>();

            // Initialize the current interval
            int[] current = intervals[0].clone();

            for (int i = 1; i < intervals.length; i++) {

                int[] next = intervals[i];

                // Check whether intervals overlap
                if (next[0] <= current[1]) {

                    // Merge overlapping intervals
                    current[1] = Math.max(current[1], next[1]);

                } else {

                    // Store the completed interval
                    result.add(current);

                    // Start a new interval
                    current = next.clone();
                }
            }

            // Add the final interval
            result.add(current);

            // Convert List<int[]> into int[][]
            int[][] output = new int[result.size()][];

            result.toArray(output);

            return output;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[][] intervals = {
                {1, 3},
                {2, 6},
                {8, 10},
                {15, 18}
        };

        System.out.println("Original intervals: "
                + Arrays.deepToString(intervals));

        int[][] result = solution.merge(intervals);

        System.out.println("Merged intervals: "
                + Arrays.deepToString(result));
    }
}

// Time Complexity: O(n log n)
// Auxiliary Space Complexity: O(n)
// Output Space Complexity: O(n)
// n = Number of intervals

package slidingWindow;

//https://www.geeksforgeeks.org/problems/minimum-swaps-required-to-bring-all-elements-less-than-or-equal-to-k-together4847/1

public class MinimumSwapsToGroupElementLessThanOrEqualToK {

    static class Solution {

        int minSwap(int[] arr, int k) {

            int n = arr.length;

            int goodCount = 0;

            // Count elements less than or equal to k
            for (int num : arr) {
                if (num <= k) {
                    goodCount++;
                }
            }

            int badCount = 0;

            // Count bad elements in the first window
            for (int i = 0; i < goodCount; i++) {
                if (arr[i] > k) {
                    badCount++;
                }
            }

            int minSwap = badCount;

            // Slide the fixed-size window
            for (int right = goodCount; right < n; right++) {

                int left = right - goodCount;

                // Remove outgoing element
                if (arr[left] > k) {
                    badCount--;
                }

                // Add incoming element
                if (arr[right] > k) {
                    badCount++;
                }

                // Update minimum swaps
                minSwap = Math.min(minSwap, badCount);
            }

            return minSwap;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] arr = {2, 1, 5, 6, 3};
        int k = 3;

        int result = solution.minSwap(arr, k);

        System.out.println("Minimum swaps required: " + result);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

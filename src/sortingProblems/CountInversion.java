package sortingProblems;

//https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1

import java.util.Arrays;

public class CountInversion {

    static class Solution {

        public int inversionCount(int[] arr) {

            // Base case
            if (arr.length < 2)
                return 0;

            int mid = arr.length / 2;

            // Divide the array into two halves
            int[] leftArr = Arrays.copyOfRange(arr, 0, mid);

            int[] rightArr = Arrays.copyOfRange(arr, mid, arr.length);

            // Count inversions in the left half
            int leftCount = inversionCount(leftArr);

            // Count inversions in the right half
            int rightCount = inversionCount(rightArr);

            // Count inversions between both halves
            int mergeCount = countOfInversion(arr, leftArr, rightArr);

            return leftCount + rightCount + mergeCount;
        }

        private int countOfInversion(int[] arr, int[] left, int[] right) {

            int i = 0;
            int j = 0;
            int k = 0;
            int count = 0;

            while (i < left.length && j < right.length) {

                if (left[i] <= right[j]) {

                    arr[k++] = left[i++];

                } else {

                    // Count all remaining inversions in the left array
                    count += left.length - i;

                    arr[k++] = right[j++];
                }
            }

            // Copy remaining left elements
            while (i < left.length) {
                arr[k++] = left[i++];
            }

            // Copy remaining right elements
            while (j < right.length) {
                arr[k++] = right[j++];
            }

            return count;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] arr = {4, 2, 3, 1, 5};

        int result = solution.inversionCount(arr);

        System.out.println("Inversion count: " + result);

        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}

// Time Complexity: O(n log n)
// Auxiliary Space Complexity: O(n)
// Recursion Stack Space: O(log n)

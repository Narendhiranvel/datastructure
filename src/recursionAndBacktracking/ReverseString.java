package recursionAndBacktracking;

//https://leetcode.com/problems/reverse-string/description/

import java.util.Arrays;

public class ReverseString {

    static class Solution {

        public void reverseString(char[] s) {

            reverse(s, 0, s.length - 1);
        }

        private void reverse(char[] s, int start, int end) {

            // Base condition
            if (start >= end)
                return;

            // Swap characters
            swap(s, start, end);

            // Recursive call with inward-moving pointers
            reverse(s, start + 1, end - 1);
        }

        private void swap(char[] s, int start, int end) {

            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        char[] s = {'h', 'e', 'l', 'l', 'o'};

        System.out.println("Original array: " + Arrays.toString(s));

        solution.reverseString(s);

        System.out.println("Reversed array: " + Arrays.toString(s));
    }
}

// Time Complexity: O(n)
// Auxiliary Space Complexity: O(n)
// Recursion Stack Space: O(n)
// Additional Output Space Complexity: O(1)

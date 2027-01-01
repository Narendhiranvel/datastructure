package recursionAndBacktracking;

//https://leetcode.com/problems/power-of-three/description/

public class PowerOfThree {

    static class Solution {

        public boolean isPowerOfThree(int n) {

            // Successful base condition
            if (n == 1)
                return true;

            // Unsuccessful base condition
            if (n <= 0 || n % 3 != 0)
                return false;

            // Reduce the problem size
            return isPowerOfThree(n / 3);
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int n = 27;

        System.out.println("Number: " + n);

        System.out.println("Is Power of Three: "
                + solution.isPowerOfThree(n));
    }
}

// Time Complexity: O(log n)
// Space Complexity: O(log n)
// Recursion Stack Space: O(log n)

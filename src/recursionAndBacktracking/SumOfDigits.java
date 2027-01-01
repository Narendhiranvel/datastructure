package recursionAndBacktracking;

//https://www.geeksforgeeks.org/problems/sum-of-digits1742/1

public class SumOfDigits {

    static class Solution {

        public int sumOfDigits(int n) {

            // Base condition
            if (n < 10)
                return n;

            // Extract the last digit
            int remainder = sumOfDigits(n % 10);

            // Remove the last digit
            int divide = n / 10;

            // Recursive call and calculation
            return sumOfDigits(divide) + remainder;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int n = 12345;

        System.out.println("Number: " + n);

        System.out.println("Sum of digits: "
                + solution.sumOfDigits(n));
    }
}

// Time Complexity: O(log n)
// Space Complexity: O(log n)
// Recursion Stack Space: O(log n)
// n = Input number (n >= 1)

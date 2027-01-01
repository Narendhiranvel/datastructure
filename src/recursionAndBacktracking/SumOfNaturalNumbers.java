package recursionAndBacktracking;

//https://www.geeksforgeeks.org/problems/reverse-coding2452/1

import java.util.Scanner;

public class SumOfNaturalNumbers {

    static class Solution {

        public int sum(int n) {

            // Base condition
            if (n == 1)
                return 1;

            // Recursive call and calculation
            return n + sum(n - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Solution solution = new Solution();

        int n = sc.nextInt();

        System.out.println("Sum: " + solution.sum(n));

        sc.close();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
// Recursion Stack Space: O(n)

package recursionAndBacktracking;

//https://www.geeksforgeeks.org/problems/print-1-to-n-without-using-loops3621/1

public class PrintOneToNWithoutLoop {

    static class Solution {

        public void printTillN(int n) {

            // Base condition
            if (n == 0)
                return;

            // Reduce the problem size
            printTillN(n - 1);

            // Print during stack unwinding
            System.out.print(n + " ");
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        int n = 5;

        solution.printTillN(n);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
// Recursion Stack Space: O(n)

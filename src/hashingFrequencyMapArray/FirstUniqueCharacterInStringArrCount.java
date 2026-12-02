package hashingFrequencyMapArray;

//https://leetcode.com/problems/first-unique-character-in-a-string/

public class FirstUniqueCharacterInStringArrCount {

    static class Solution {

        public int firstUniqChar(String s) {

            int n = s.length();

            int[] count = new int[26];

            // Count character frequencies
            for (int i = 0; i < n; i++) {

                char ch = s.charAt(i);

                int index = ch - 'a';

                count[index]++;
            }

            // Find the first non-repeating character
            for (int i = 0; i < n; i++) {

                char ch = s.charAt(i);

                int index = ch - 'a';

                if (count[index] == 1) {
                    return i;
                }
            }

            return -1;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "loveleetcode";

        int result = solution.firstUniqChar(s);

        System.out.println("First unique character index: " + result);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
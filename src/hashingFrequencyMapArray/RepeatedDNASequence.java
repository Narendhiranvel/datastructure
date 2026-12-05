package hashingFrequencyMapArray;

//https://leetcode.com/problems/repeated-dna-sequences/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepeatedDNASequence {

    static class Solution {

        public List<String> findRepeatedDnaSequences(String s) {

            List<String> result = new ArrayList<>();

            if (s.length() < 10) {
                return result;
            }

            Map<String, Integer> map = new HashMap<>();

            StringBuilder sb = new StringBuilder();

            // Build the initial window of length 10
            for (int i = 0; i < 10; i++) {

                char ch = s.charAt(i);

                sb.append(ch);
            }

            // Store the initial DNA sequence
            map.put(sb.toString(),
                    map.getOrDefault(sb.toString(), 0) + 1);

            int left = 10;
            int right = s.length();

            // Slide the fixed-size window
            for (int i = left; i < right; i++) {

                // Remove outgoing character
                sb.deleteCharAt(0);

                // Add incoming character
                sb.append(s.charAt(i));

                // Update sequence frequency
                map.put(sb.toString(),
                        map.getOrDefault(sb.toString(), 0) + 1);
            }

            // Collect sequences occurring more than once
            for (Map.Entry<String, Integer> entry : map.entrySet()) {

                if (entry.getValue() > 1) {
                    result.add(entry.getKey());
                }
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";

        List<String> result =
                solution.findRepeatedDnaSequences(s);

        System.out.println("Repeated DNA sequences: " + result);
    }
}

// Time Complexity: O(n) average
// Auxiliary Space Complexity: O(n)
// Output Space Complexity: O(n)

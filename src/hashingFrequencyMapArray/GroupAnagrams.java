package hashingFrequencyMapArray;

//https://leetcode.com/problems/group-anagrams/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    static class Solution {

        public List<List<String>> groupAnagrams(String[] strs) {

            Map<Map<Character, Integer>, List<String>> groupMap =
                    new HashMap<>();

            for (String s : strs) {

                Map<Character, Integer> charMap = new HashMap<>();

                // Calculate character frequencies
                for (int i = 0; i < s.length(); i++) {

                    char ch = s.charAt(i);

                    charMap.put(ch, charMap.getOrDefault(ch, 0) + 1);
                }

                // Create a new group if the frequency map does not exist
                if (!groupMap.containsKey(charMap)) {
                    groupMap.put(charMap, new ArrayList<>());
                }

                // Add the string to its corresponding anagram group
                groupMap.get(charMap).add(s);
            }

            return new ArrayList<>(groupMap.values());
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> result = solution.groupAnagrams(strs);

        System.out.println("Grouped anagrams: " + result);
    }
}

// Time Complexity: O(n * k) average
// Auxiliary Space Complexity: O(n)
// Output Space Complexity: O(n)
// n = Number of strings
// k = Maximum length of a string
// Assuming a fixed lowercase English alphabet

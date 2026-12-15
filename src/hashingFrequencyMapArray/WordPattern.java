package hashingFrequencyMapArray;

//https://leetcode.com/problems/word-pattern/description/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordPattern {

    static class Solution {

        public boolean wordPattern(String pattern, String s) {

            List<String> wordList = new ArrayList<>();
            StringBuilder sb = new StringBuilder();

            // Extract individual words from the string
            for (int i = 0; i < s.length(); i++) {

                char ch = s.charAt(i);

                if (ch != ' ') {
                    sb.append(ch);
                } else {
                    wordList.add(sb.toString());
                    sb.setLength(0);
                }
            }

            // Add the last word
            if (sb.length() > 0) {
                wordList.add(sb.toString());
            }

            // Validate pattern length and word count
            if (pattern.length() != wordList.size()) {
                return false;
            }

            Map<Character, String> mapPattern = new HashMap<>();
            Map<String, Character> wordPattern = new HashMap<>();

            for (int i = 0; i < pattern.length(); i++) {

                char ch = pattern.charAt(i);
                String word = wordList.get(i);

                // Validate character-to-word mapping
                if (mapPattern.containsKey(ch)
                        && !mapPattern.get(ch).equals(word)) {
                    return false;
                }

                // Validate word-to-character mapping
                if (wordPattern.containsKey(word)
                        && wordPattern.get(word) != ch) {
                    return false;
                }

                // Store bidirectional mappings
                mapPattern.put(ch, word);
                wordPattern.put(word, ch);
            }

            return true;
        }
    }

    public static void main(String[] args) {

        Solution solution = new Solution();

        String pattern = "abba";
        String s = "dog cat cat dog";

        boolean result = solution.wordPattern(pattern, s);

        System.out.println("Follows word pattern: " + result);
    }
}

// Time Complexity: O(n + m) average
// Space Complexity: O(n)
// n = Length of string s
// m = Length of pattern

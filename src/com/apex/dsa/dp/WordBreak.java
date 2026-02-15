package com.apex.dsa.dp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {

        Set<String> wordSet = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true; // Empty string can be segmented

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                String sub = s.substring(j, i);
                if (dp[j] && wordSet.contains(sub)) {
                    dp[i]  = true;
                    break;              }
            }
        }

        return dp[s.length()];


    }


    public boolean wordBreakStartsWith(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // Empty string is segmentable

        for (int i = 0; i < n; i++) {
            if (!dp[i]) continue;

            for (String word : wordDict) {
                int len = word.length();
                int end = i + len;

                if (end <= n && s.startsWith(word, i)) {
                    dp[end] = true;
                }
            }
        }

        return dp[n];
    }



    // Example usage
    public static void main(String[] args) {
        WordBreak wb = new WordBreak();
        String s = "leetcode";
        List<String> wordDict = Arrays.asList("leet", "code");
        System.out.println(wb.wordBreak(s, wordDict)); // Output: true
        System.out.println(wb.wordBreakStartsWith(s, wordDict)); // Output: true
        System.out.println(wb.wordBreakStartsWith("beatcode", wordDict));
    }

}

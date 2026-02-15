package com.apex.dsa.graph.binarytree;

import java.util.*;

public class LetterCombinationsBFS {
    private static final Map<Character, String> phoneMap = Map.of(
            '2', "abc", '3', "def", '4', "ghi", '5', "jkl",
            '6', "mno", '7', "pqrs", '8', "tuv", '9', "wxyz"
    );

    static List<String> letterCombinations(String digits) {
        if (digits == null || digits.isEmpty()) return new ArrayList<>();

        Queue<String> queue = new LinkedList<>();
        queue.offer("");

        for (char digit : digits.toCharArray()) {
            String letters = phoneMap.get(digit);
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String combination = queue.poll();
                for (char ch : letters.toCharArray()) {
                    queue.offer(combination + ch);
                }
            }
        }
        return new ArrayList<>(queue);
    }

    public static void main(String[] args) {
        System.out.println(letterCombinations("23"));
    }
}


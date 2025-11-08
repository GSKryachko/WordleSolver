package org.example;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class LessGreedyStrategy implements Strategy{
    @Override
    public String choose(List<String> words) {
        if (words.isEmpty()) {
            return null;
        }
        HashMap<Character, Integer> scores = new HashMap<>();
        for (String word: words) {
            for (int i = 0; i < word.length(); i ++) {
                scores.merge(word.charAt(i), 1, Integer::sum);
            }
        }
        return words.stream().max(Comparator.comparingInt((x) -> scoreWord(scores, x))).get();
    }

    private int scoreWord(HashMap<Character, Integer> scores, String word) {
        int sum = 0;
        HashSet<Character> seen = new HashSet<>();
        for (int i = 0; i < word.length(); i ++) {
            if (seen.contains(word.charAt(i))) {
                continue;
            }
            seen.add(word.charAt(i));
            sum += scores.get(word.charAt(i));
        }
        return sum;
    }
}

package org.example;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

public class MostNewLettersStrategy implements Strategy{
    @Override
    public String choose(List<String> words) {
        if (words.isEmpty()) {
            return null;
        }
        return words.stream().max(Comparator.comparingInt(this::scoreWord)).get();
    }

    private int scoreWord(String word) {
        HashSet<Character> seen = new HashSet<>();
        for (int i = 0; i < word.length(); i ++) {
            seen.add(word.charAt(i));
        }
        return seen.size();
    }
}

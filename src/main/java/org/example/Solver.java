package org.example;

import java.util.*;
import java.util.stream.IntStream;

public class Solver {

    private final Strategy strategy;
    private List<String> words;
    private final List<Hypotheses> hypotheses;
    private final HashMap<Character, Integer> maxCounts;
    private final HashMap<Character, Integer> minCounts;

    public Solver(List<String> words, Strategy strategy) {
        this.strategy = strategy;
        this.words = words;
        String alphabet = extractAlphabet(words);
        maxCounts = new HashMap<>();
        minCounts = new HashMap<>();
        this.hypotheses = IntStream.range(0, 5).mapToObj(_ -> new Hypotheses()).toList();
        for(int i = 0, n = alphabet.length(); i < n ; i++) {
            maxCounts.put(alphabet.charAt(i), 100);
            minCounts.put(alphabet.charAt(i), 0);
        }
    }

    public String chooseBestWord() {
        return strategy.choose(words);
    }

    // a hack for the @CrossValidationStrategy, probably needs to be refactored.
    public int getWordsCount() {
        return words.size();
    }

    public boolean isGoodWord(String word) {
        for (int i = 0; i < word.length(); i++) {
            if (hypotheses.get(i).right != null && hypotheses.get(i).right != word.charAt(i)) {
                return false;
            }
            if (hypotheses.get(i).wrong.contains(word.charAt(i))){
                return false;
            }
        }
        return isLetterCountBounded(word);
    }

    public Solver updateWords(String guess, List<LetterStatus> mask) {
        final HashMap<Character, Integer> counts = new HashMap<>();
        final HashSet<Character> bannedLetters = new HashSet<>();
        for (int i = 0; i < mask.size(); i++) {
            if (mask.get(i) == LetterStatus.WRONG_LETTER) {
                bannedLetters.add(guess.charAt(i));
            }
            if (mask.get(i) == LetterStatus.CORRECT) {
                hypotheses.get(i).right = guess.charAt(i);
                counts.merge(guess.charAt(i), 1, Integer::sum);
            }
            if (mask.get(i) == LetterStatus.WRONG_POSITION) {
                hypotheses.get(i).wrong.add(guess.charAt(i));
                counts.merge(guess.charAt(i), 1, Integer::sum);
            }
        }
        for (Character letter: counts.keySet()) {
            minCounts.put(letter, Integer.max(minCounts.get(letter), counts.get(letter)));
        }
        for (Character letter: bannedLetters) {
            maxCounts.put(letter, Integer.min(maxCounts.get(letter), counts.getOrDefault(letter, 0)));
        }

        words = words.stream().filter(this::isGoodWord).toList();
        return this;
    }

    private boolean isLetterCountBounded(String word) {
        final HashMap<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            counts.merge(word.charAt(i),1, Integer::sum);
        }

        for (Character character : counts.keySet()) {
            if (minCounts.get(character) > counts.get(character) || counts.get(character) > maxCounts.get(character)) {
                return false;
            }
        }

        return true;
    }

    private static String extractAlphabet(List<String> words) {
        final Set<Character> chars = new HashSet<>();
        for (String word: words) {
            for(int i = 0, n = word.length() ; i < n ; i++) {
                chars.add(word.charAt(i));
            }
        }
        return String.valueOf(chars.stream().toList());
    }
}

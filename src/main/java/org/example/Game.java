package org.example;
import java.util.*;

public class Game {
    public final String word;
    public final Solver solver;
    public boolean finished;
    public int turns;

    public Game(String word, Solver solver) {
        this.word = word;
        this.solver = solver;
    }

    public void Play() {
        while (!finished) {
            String guess = solver.chooseBestWord();
            if (guess == null) {
                finished = true;
                turns -= 1;
            }
            turns += 1;
            if (Objects.equals(guess, word)) {
                finished = true;
                return;
            }

            List<LetterStatus> mask = buildMask(guess, word);
//            System.out.printf("Guess: %s, Mask: %s\n", guess, mask);
            solver.updateWords(guess, mask);
        }
    }

    public static List<LetterStatus> buildMask(String guess, String word) {
        List<LetterStatus> mask = Arrays.asList(new LetterStatus[5]);

        HashMap<Character, Integer> remainingCounts = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            remainingCounts.merge(word.charAt(i), 1, Integer::sum);
        }
        for (int i = 0; i < guess.length(); i ++ ){
            if (guess.charAt(i) == word.charAt(i)) {
                mask.set(i, LetterStatus.CORRECT);
                remainingCounts.put(guess.charAt(i), remainingCounts.get(guess.charAt(i)) - 1);
            }
        }
        for (int i = 0; i < guess.length(); i ++ ){
            if (guess.charAt(i) == word.charAt(i)) {
                continue;
            }

            if (remainingCounts.getOrDefault(guess.charAt(i), 0) > 0) {
                mask.set(i, LetterStatus.WRONG_POSITION);
                remainingCounts.put(guess.charAt(i), remainingCounts.get(guess.charAt(i)) - 1);
            } else {
                mask.set(i, LetterStatus.WRONG_LETTER);
            }
        }
        return mask;
    }
}

package org.example;

import java.util.List;
// Smart but way to slow
public class CrossValidationStrategy implements Strategy{
    @Override
    public String choose(List<String> words) {
        int min = Integer.MAX_VALUE;
        String bestWord = words.getFirst();
        for (String guessCandidate: words) {
            int max = Integer.MIN_VALUE;
            for (String possibleCorrectAnswer: words) {
                Solver solver = new Solver(words, null);
                var mask = Game.buildMask(guessCandidate, possibleCorrectAnswer);
                solver.updateWords(guessCandidate, mask);
                max = Integer.max(max, solver.getWordsCount());
            }
            if (max < min) {
                min = max;
                bestWord = guessCandidate;
            }
            System.out.printf("Done checking %s \n", guessCandidate);
        }
        return bestWord;
    }

}

package org.example;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.Console;

public class InteractiveSolver {
    static void main() throws IOException {
        Console console = System.console();

        if (console == null) {
            System.err.println("No console available. Run from a terminal.");
            return;
        }

        List<String> words = FileReader.read();
        Solver solver = new Solver( words, new LessGreedyStrategy());
        while (true) {
            String guess = solver.chooseBestWord();
            String inputLine = console.readLine(String.format("Try %s and type the resulting mask here\n. For correct letters use G, for wrong letters use R, for letters in wrong positions use Y, like GGRYY for example\n", solver.chooseBestWord()));
            List<LetterStatus> mask = Parse(inputLine);
            solver.updateWords(guess, mask);
        }
    }

    static List<LetterStatus>Parse(String input) {
        List<LetterStatus> answer = new ArrayList<>();
        for (int i = 0; i < input.length(); i ++) {
            switch (input.charAt(i)) {
                case 'G':
                    answer.add(LetterStatus.CORRECT);
                    break;
                case 'R':
                    answer.add(LetterStatus.WRONG_LETTER);
                    break;
                case 'Y':
                    answer.add(LetterStatus.WRONG_POSITION);
                    break;
            }
        }
        return answer;
    }
}

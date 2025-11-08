package org.example;

import java.util.List;

public class StrategyTester {
    static void Test(List<String> words, Strategy strategy) {
        System.out.printf("Testing the %s strategy\n", strategy.getClass());
        int wins = 0;
        int totalTurnCount = 0;
        for (String word : words) {
            Solver solver = new Solver(words, strategy);
            Game game = new Game(word, solver);
            game.Play();
            if (game.turns != -1) {
                wins += 1;
                totalTurnCount += game.turns;
            }
        }
        System.out.printf("%d wins out of the total of %d. The ratio is %d\n", wins, totalTurnCount, wins/words.size());
        System.out.printf("%d turns on average\n", totalTurnCount/wins);
    }
}

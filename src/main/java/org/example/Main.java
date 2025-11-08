package org.example;

import java.io.IOException;
import java.util.List;

public class Main {
    static void main() throws IOException {
        List<String> words = FileReader.read();

        StrategyTester.Test(words, new GreedyStrategy());
        StrategyTester.Test(words, new LessGreedyStrategy());
        StrategyTester.Test(words, new MostNewLettersStrategy());
    }
}

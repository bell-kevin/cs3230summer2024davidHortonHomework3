package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class HowAreYouAnswerGenerator implements AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I'm just a program, so I don't have feelings.",
            "As a bot, I don't have feelings, but I'm functioning as expected!"
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

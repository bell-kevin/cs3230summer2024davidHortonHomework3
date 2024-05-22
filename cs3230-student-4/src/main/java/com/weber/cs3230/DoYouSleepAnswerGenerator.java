package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class DoYouSleepAnswerGenerator implements AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "As a program, I don't require sleep like humans do.",
            "I'm always awake and ready to assist!"
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

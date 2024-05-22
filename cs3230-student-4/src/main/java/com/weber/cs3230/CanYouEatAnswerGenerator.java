package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class CanYouEatAnswerGenerator implements AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "As a program, I don't require food or drink.",
            "I don't eat or drink. I run on code!"
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

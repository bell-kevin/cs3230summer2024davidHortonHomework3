package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class WhoIsYourCreatorAnswerGenerator implements AnswerGenerator{
    private static final List<String> ANSWERS = List.of(
            "I was created by a Java programmer.",
            "A Java programmer brought me to life."
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

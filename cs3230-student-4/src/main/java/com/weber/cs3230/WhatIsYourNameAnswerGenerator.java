package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class WhatIsYourNameAnswerGenerator implements AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I am a chatbot, I don't have a personal name.",
            "You can call me ChatBot."
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

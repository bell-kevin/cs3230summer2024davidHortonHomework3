package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public class WhatsTheWeatherLikeTodayAnswerGenerator implements AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I'm not connected to the internet, so I can't check.",
            "As a bot, I don't have real-time capabilities."
    );

    @Override
    public String generateAnswer() {
        Random random = new Random();
        return ANSWERS.get(random.nextInt(ANSWERS.size()));
    }
}

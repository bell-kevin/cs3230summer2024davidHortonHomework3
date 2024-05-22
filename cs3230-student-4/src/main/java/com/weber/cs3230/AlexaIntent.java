package com.weber.cs3230;

public enum AlexaIntent {
    HOW_ARE_YOU("HowAreYou", new HowAreYouAnswerGenerator()),
    WHAT_IS_YOUR_FAVORITE_COLOR("WhatIsYourFavoriteColor", new WhatIsYourFavoriteColorAnswerGenerator()),
    TELL_ME_A_JOKE("TellMeAJoke", new TellMeJokeAnswerGenerator()),
    WHATS_THE_WEATHER_LIKE_TODAY("WhatsTheWeatherLikeToday", new WhatsTheWeatherLikeTodayAnswerGenerator()),
    WHO_IS_YOUR_CREATOR("WhoIsYourCreator", new WhoIsYourCreatorAnswerGenerator()),
    WHAT_IS_YOUR_NAME("WhatIsYourName", new WhatIsYourNameAnswerGenerator()),
    CAN_YOU_TELL_ME_A_FACT("CanYouTellMeFact", new CanYouTellMeFactAnswerGenerator()),
    WHAT_IS_THE_MEANING_OF_LIFE("WhatIsTheMeaningOfLife", new WhatIsTheMeaningOfLifeAnswerGenerator()),
    DO_YOU_SLEEP("DoYouSleep", new DoYouSleepAnswerGenerator()),
    CAN_YOU_EAT("CanYouEat", new CanYouEatAnswerGenerator());

    private final String intentName;
    private final AnswerGenerator answerGenerator;

    AlexaIntent(String intentName, AnswerGenerator answerGenerator) {
        this.intentName = intentName;
        this.answerGenerator = answerGenerator;
    }

    public String getIntentName() {
        return intentName;
    }

    public AnswerGenerator getAnswerGenerator() {
        return answerGenerator;
    }

    public static AlexaIntent fromString(String intentName) {
        for (AlexaIntent intent : AlexaIntent.values()) {
            if (intent.intentName.equalsIgnoreCase(intentName)) {
                return intent;
            }
        }
        throw new IllegalArgumentException("No intent with name " + intentName);
    }
}
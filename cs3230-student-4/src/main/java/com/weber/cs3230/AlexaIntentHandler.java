package com.weber.cs3230;

import com.weber.cs3230.dto.Answer;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.stereotype.Service;

@Service
public class AlexaIntentHandler {

    public String handleIntent(String intentName) {
        try {
            AlexaIntent intent = AlexaIntent.fromString(intentName);
            return intent.getAnswerGenerator().generateAnswer();
        } catch (IllegalArgumentException e) {
            return "I'm not sure how to handle that request.";
        }
    }
}
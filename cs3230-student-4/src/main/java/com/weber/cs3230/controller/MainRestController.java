package com.weber.cs3230.controller;

import com.weber.cs3230.AlexaIntentHandler;
import com.weber.cs3230.dto.Answer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/answer")
public class MainRestController {

    @Autowired
    private AlexaIntentHandler alexaIntentHandler;

    @GetMapping("/{intentName}")
    public Answer getAnswer(@PathVariable String intentName) {
        String response = alexaIntentHandler.handleIntent(intentName);
        return new Answer(response);
    }
}

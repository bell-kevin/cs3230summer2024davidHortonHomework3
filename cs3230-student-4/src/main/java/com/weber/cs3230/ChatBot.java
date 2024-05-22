package com.weber.cs3230;

import java.util.*;

public class ChatBot {
    private final Map<String, List<QuestionAnswerPair>> responses;
    private final Map<String, Integer> answerFrequency;
    private final Set<String> askedQuestions;

    public ChatBot() {
        responses = new HashMap<>();
        answerFrequency = new HashMap<>();
        askedQuestions = new HashSet<>();

        List<QuestionAnswerPair> responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("How are you?", "I'm just a program, so I don't have feelings."));
        responseList.add(new QuestionAnswerPair("How are you?","As a bot, I don't have feelings, but I'm functioning as expected!"));
        responses.put("How are you?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("What is your favorite color?", "I don't have eyes to see colors."));
        responseList.add(new QuestionAnswerPair("What is your favorite color?","As a bot, I don't perceive colors."));
        responses.put("What is your favorite color?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("Tell me a joke.","Why don't scientists trust atoms? Because they make up everything!"));
        responseList.add(new QuestionAnswerPair("Tell me a joke.","Have you heard about the mathematician who’s afraid of negative numbers? He will stop at nothing to avoid them!"));
        responses.put("Tell me a joke.", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("What's the weather like today?","I'm not connected to the internet, so I can't check."));
        responseList.add(new QuestionAnswerPair("What's the weather like today?","As a bot, I don't have real-time capabilities."));
        responses.put("What's the weather like today?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("Who is your creator?","I was created by a Java programmer."));
        responseList.add(new QuestionAnswerPair("Who is your creator?","A Java programmer brought me to life."));
        responses.put("Who is your creator?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("What is your name?","I am a chatbot, I don't have a personal name."));
        responseList.add(new QuestionAnswerPair("What is your name?","You can call me ChatBot."));
        responses.put("What is your name?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("Can you tell me a fact?","Did you know? The Eiffel Tower can be 15 cm taller during the summer due to the expansion of the iron on hot days."));
        responseList.add(new QuestionAnswerPair("Can you tell me a fact?","Here's a fun fact: A day on Venus is longer than a year on Venus."));
        responses.put("Can you tell me a fact?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("What is the meaning of life?","As a program, I don't have personal experiences, but many humans find meaning in connection with others, exploring interests, and pursuing goals."));
        responseList.add(new QuestionAnswerPair("What is the meaning of life?","As a bot, I don't ponder existential questions. But some humans argue it's 42."));
        responses.put("What is the meaning of life?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("Do you sleep?","As a program, I don't require sleep like humans do."));
        responseList.add(new QuestionAnswerPair("Do you sleep?","I'm always awake and ready to assist!"));
        responses.put("Do you sleep?", responseList);

        responseList = new ArrayList<>();
        responseList.add(new QuestionAnswerPair("Can you eat?","As a program, I don't require food or drink."));
        responseList.add(new QuestionAnswerPair("Can you eat?","I don't eat or drink. I run on code!"));
        responses.put("Can you eat?", responseList);
    }

    public void startChat() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Hello! Ask me a question or press 'q' to quit.");

        while (true) {
            System.out.print("You: ");
            String question = scanner.nextLine();

            if ("q".equalsIgnoreCase(question)) {
                System.out.println("Goodbye!");
                System.out.println("Questions asked: " + askedQuestions);
                System.out.println("Answer frequency: " + answerFrequency);
                break;
            }

            askedQuestions.add(question);

            List<QuestionAnswerPair> responseList = responses.getOrDefault(question, List.of(new QuestionAnswerPair(question, "Sorry, I don't understand that question.")));
            int index = random.nextInt(responseList.size());
            String response = responseList.get(index).getAnswer();

            answerFrequency.put(response, answerFrequency.getOrDefault(response, 0) + 1);

            System.out.println("Bot: " + response);
        }

        scanner.close();
    }
}
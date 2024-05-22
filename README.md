<a name="readme-top"></a>

# CS 3230 Assignment #3

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework3/blob/main/Screenshot%20from%202024-05-21%2023-13-34.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework3/blob/main/Screenshot%20from%202024-05-21%2023-14-12.png)

Goal: make your chatbot into a RESTful API which Alexa will be invoking in a couple weeks.

Instructions:

● Do “git checkout -b assignment3” from the branch that has your work for assignment #2.

● Write some code:

○ Building off of last week, we’re gonna convert your slightly smarter terminal chatbot
program into a RESTful API.

○ You should have received an invite to this private GitHub repo (contact me ASAP if you
didn’t get the invite): https://github.com/davidhorton/cs3230-alexa-service-base

○ You’ll need to manually copy files from this new repo into your project you’ve been
working in. Here’s the files that are new or changed that you need to copy over:

■ build.gradle

■ settings.gradle

■ system.properties

■ src/main/java/com/weber/cs3230/AlexaIntent.java

■ src/main/java/com/weber/cs3230/AlexaIntentHandler.java

■ src/main/java/com/weber/cs3230/AlexaServiceApplication.java

■ src/main/java/com/weber/cs3230/controller/MainRestController.java

■ src/main/java/com/weber/cs3230/dto/Answer.java

■ src/main/resources/application.properties

○ After you copy over the build.gradle, make sure you refresh the gradle project inside
IntelliJ (see screenshot on page 2)

○ After you’ve refreshed you should be able to test that the service works locally. Run the
main method in AlexaServiceApplication.java to start it on port 8080 on your computer (if
you need to change the port you can do that in the application.properties file):

■ Open this URL in your browser: http://localhost:8080/answer/test

■ You should see text that says this:

{"text":"nice job, your service is up and running! Here's what you passed: test"}

■ You can also use curl or Postman or something like that to test it. Bottom line is
to send an HTTP Get request to that URL above.

○ Create an interface whose job it will be to generate the text answers. It only needs 1
method and it should return a String and shouldn’t have any arguments.

○ Create an implementation of this interface for each of your questions.

○ All of the logic from last week where you have multiple answers and they are
randomized should all still exist in this new service.

○ Put all of your questions into the AlexaIntent enum.

○ Each item in the AlexaIntent enum should have a unique intentName value.

○ Create an instance variable on your AlexaIntent enum whose type is the interface you
created earlier and add it to the enum constructor. Give it a “getter” method.

○ For each item in the AlexaIntent enum it should instantiate the correct implementation of
the interface that you created and pass it into the constructor.

○ Uncomment that code in AlexaIntentHandler and it should work something like that! Just
replace my “AnswerGenerator” code with the interface that you have created.

○ Make calls to http://localhost:8080/answer/{intentName} to test that the answer
responses are working.

● Double check that the project compiles and everything works

    Testing the Service

Finally, start the service and test it using the provided URL.

java

// src/main/java/com/weber/cs3230/AlexaServiceApplication.java
package com.weber.cs3230;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AlexaServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AlexaServiceApplication.class, args);
    }
}

Start the application by running the main method in AlexaServiceApplication.java. Test the service by navigating to http://localhost:8080/answer/HowAreYou or other intents you have implemented.

This completes the implementation. The project should now be ready for integration with Amazon Alexa.

● Stage your changes: git add .

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment3

● Run the generateAssignmentFile gradle task

● Upload the submitToCanvas.asn file to Canvas

Here’s the rubric for how the 30 total points are divvied up:

Points Item

10 The project compiles

10 Calls to http://localhost:8080/answer/{intentName} generate responses

5 A new interface was created with 1 method that returns a string and has no
arguments, and an implementation was created for each question.

3 Each question appears in the AlexaIntent enum and has a corresponding
implementation of your new interface.

2 You didn’t break the functionality from last week (multiple answers,
randomized).

Here’s that screenshot I mentioned of the gradle refresh project button in IntelliJ:

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework3/blob/main/Screenshot%20from%202024-05-21%2023-32-35.png)


--------------------------------------------------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

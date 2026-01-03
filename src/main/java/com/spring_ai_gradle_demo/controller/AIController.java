// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.spring_ai_gradle_demo.controller".
package com.spring_ai_gradle_demo.controller;

// Importing the AIService class.
// This contains the business logic for interacting with the AI model.
import com.spring_ai_gradle_demo.service.AIService;

// Importing Spring annotations and classes for building REST APIs.
import org.springframework.beans.factory.annotation.Autowired;   // Used to automatically inject dependencies.
import org.springframework.web.bind.annotation.PostMapping;     // Maps HTTP POST requests to a method.
import org.springframework.web.bind.annotation.RequestBody;     // Binds the request JSON body to a Java object or string.
import org.springframework.web.bind.annotation.RequestMapping;  // Maps a base URL to this controller.
import org.springframework.web.bind.annotation.RestController;  // Marks this class as a REST controller.

// @RestController tells Spring:
// "This class will handle REST API requests and return responses directly (usually JSON or text)."
@RestController

// @RequestMapping("/api/ai/") means:
// All URLs handled by this controller will start with "/api/ai/".
// Example: http://localhost:8080/api/ai/generate
@RequestMapping("/api/ai/")
public class AIController {

    // @Autowired tells Spring:
    // "Automatically inject the AIService bean here."
    // This allows us to call methods from AIService without manually creating an object.
    @Autowired
    private AIService aiService;

    // @PostMapping("/generate") means:
    // This method will run when the user sends a POST request to "/api/ai/generate".
    // Example: POST http://localhost:8080/api/ai/generate
    //
    // @RequestBody String prompt:
    // - Takes the request body (the text sent by the user) and binds it to the variable "prompt".
    // - Example request body: "Write a poem about spring."
    //
    // The method then calls aiService.genrateText(prompt),
    // which sends the prompt to the AI model and returns the generated text.
    @PostMapping("/generate")
    public String generateText(@RequestBody String prompt) {
        return aiService.genrateText(prompt);
    }
}
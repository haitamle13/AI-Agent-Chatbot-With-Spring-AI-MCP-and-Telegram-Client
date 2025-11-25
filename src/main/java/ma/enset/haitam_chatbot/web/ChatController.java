package ma.enset.haitam_chatbot.web;


import ma.enset.haitam_chatbot.agents.AiAgent;
import reactor.core.publisher.Flux;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private AiAgent aiAgent;
    public ChatController(AiAgent aiAgent) {
        this.aiAgent = aiAgent;
    }
    @GetMapping("/chat")
    public Flux<String> chat(String query) {
        return aiAgent.askAgent(query);
    }

}


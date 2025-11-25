package ma.enset.haitam_chatbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class AiAgent {

    private final ChatClient chatClient;

    public AiAgent(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public Flux<String> askAgent(String query) {
        return chatClient.prompt()
                .user(query)
                .stream()
                .content();
    }
}

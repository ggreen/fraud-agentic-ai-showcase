package io.cloudNativeData.alarm.source;


import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.model.openai.autoconfigure.*;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("ollama")
@ConditionalOnProperty(
        prefix = "spring.ai.model",
        name = "chat",
        havingValue = "ollama",
        matchIfMissing = true // set to true if you want this as default when the key isn't provided
)
@EnableAutoConfiguration(exclude = {
        OpenAiChatAutoConfiguration.class,
        OpenAiDecisionAutoConfiguration.class,
        OpenAiEmbeddingAutoConfiguration.class,
        OpenAiImageAutoConfiguration.class,
        OpenAiModerationAutoConfiguration.class,
        OpenAiAudioSpeechAutoConfiguration.class,
        OpenAiAudioTranscriptionAutoConfiguration.class
})
@Slf4j
public class OllamaConfig {
    public OllamaConfig() {
        log.info("OllamaConfig initialized");
    }
}

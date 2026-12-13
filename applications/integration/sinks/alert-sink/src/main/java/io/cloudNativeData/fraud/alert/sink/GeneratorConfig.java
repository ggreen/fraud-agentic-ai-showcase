package io.cloudNativeData.fraud.alert.sink;

import nyla.solutions.core.util.Text;
import nyla.solutions.core.util.text.TextGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeneratorConfig {
    @Bean
    TextGenerator textGenerator() {
        return Text.generator();
    }
}

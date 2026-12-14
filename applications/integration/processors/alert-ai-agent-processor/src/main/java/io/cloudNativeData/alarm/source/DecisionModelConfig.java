package io.cloudNativeData.alarm.source;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import io.cloudNativeData.alarm.source.properties.DecisionRuleProperties;

@Configuration
@Profile("decisionModel")
@EnableConfigurationProperties(DecisionRuleProperties.class)
public class DecisionModelConfig {
}

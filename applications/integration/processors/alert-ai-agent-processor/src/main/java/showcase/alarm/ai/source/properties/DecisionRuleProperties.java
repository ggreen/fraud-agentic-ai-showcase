package showcase.alarm.ai.source.properties;


import lombok.Builder;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "fraud.rule")
@Builder
public record DecisionRuleProperties(String prompt,
                                     String isFraudQuestion,
                                     Map<String,String> alertSeverityRulesMap) {

}

package io.cloudNativeData.alarm.source.properties;


import lombok.Builder;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "fraud.rule")
@Builder
public record DecisionRuleProperties(String prompt,
                                     String isFraudQuestion,
                                     String whenYes,
                                     String whenNo,
                                     String levelScoreQuestion,
                                     String[] levelOptions,
                                     String ruleChoiceQuestion,
                                     Map<String,String> alertSeverityRulesMap) {

}

package io.cloudNativeData.alarm.source.service.ai.impl;

import io.cloudNativeData.fraud.domains.Activity;
import io.cloudNativeData.fraud.domains.Alert;
import lombok.extern.slf4j.Slf4j;
import nyla.solutions.core.util.Text;
import nyla.solutions.core.util.text.TextFormatter;
import org.springframework.ai.decision.DecisionModel;
import org.springframework.ai.decision.DecisionPrompt;
import org.springframework.ai.decision.question.ChoiceQuestion;
import org.springframework.ai.decision.question.ScoreQuestion;
import org.springframework.ai.decision.question.YesNoQuestion;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import io.cloudNativeData.alarm.source.properties.DecisionRuleProperties;
import io.cloudNativeData.alarm.source.service.ai.AlertsModelInference;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@Profile("decisionModel")
public class DecisionModelFraudInference implements AlertsModelInference {
    private final DecisionModel decisionModel;
    private final DecisionRuleProperties decisionRuleProperties;
    //    private final String[] levelOptions = new String[]{"low", "medium", "high", "critical"};
    private final TextFormatter formatter = Text.format();

    public DecisionModelFraudInference(@Qualifier("ollamaDecisionModel") DecisionModel decisionModel,
                                       DecisionRuleProperties decisionRuleProperties) {
        this.decisionModel = decisionModel;
        this.decisionRuleProperties = decisionRuleProperties;
    }

    private static String formatActivities(List<Activity> activities) {
        return activities.stream()
                .map(a -> "- time: %s | account: %s | %s".formatted(a.time(), a.account(), a.activity()))
                .collect(java.util.stream.Collectors.joining("\n"));
    }

    @Override
    public List<Alert> determineAlert(List<Activity> listOfActivities) {

        log.info("INPUT activities: {}", listOfActivities);

        var prompt = DecisionPrompt.builder()
                .text(decisionRuleProperties.prompt() + formatActivities(listOfActivities))
                .question("is_fraud", YesNoQuestion.builder()
                        .text(decisionRuleProperties.isFraudQuestion())
                        .whenYes(decisionRuleProperties.whenYes())
                        .whenNo(decisionRuleProperties.whenNo())
                        .build())
                .question("level", ScoreQuestion.of(
                        decisionRuleProperties.levelScoreQuestion(),
                        decisionRuleProperties.levelOptions()))
                .question("rule_triggered", ChoiceQuestion.builder()
                        .text(decisionRuleProperties.ruleChoiceQuestion())
                        .options(decisionRuleProperties.alertSeverityRulesMap())
                        .build())
                .build();

        log.info("Calling decision model PROMPT: {}", prompt);

        var start = System.currentTimeMillis();
        var response = decisionModel.call(prompt);
        var end = System.currentTimeMillis();

        // Apply probability thresholds before acting on the decision
        if (!response.getYesNo("is_fraud").isYes(0.75)) {
            return null;
        }

        var score = response.getScore("level");
        var nearLevel = score.getNearestLevel();

        var level = this.decisionRuleProperties.levelOptions()[nearLevel];
        var ruleChoice = response.getChoice("rule_triggered");
        var reason = decisionRuleProperties.alertSeverityRulesMap().get(ruleChoice.getValue());
        var time = formatter.formatDate(LocalDateTime.now(), "HH:mm");

        var account = listOfActivities.stream().findFirst().get().account();
        var alert = List.of(Alert.builder()
                .level(level)
                .time(time)
                .account(account)
                .event(reason).build()
        );

        log.info("Decision alert is {} in call time: {} ms", alert, end - start);

        return alert;
    }
}

package showcase.alarm.ai.source.service.ai.impl;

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
import showcase.alarm.ai.source.service.ai.AlertsModelInference;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@Profile("decisionModel")
public class DecisionModelFraudInference implements AlertsModelInference {
    private final DecisionModel decisionModel;
    private final static String fraudPrompt = """
            Evaluate the following JSON list of Activity records.
            Each record contains top-level fields: 'id', 'account', 'icon', 'time' (HH:mm:ss a), and 'activity' 
            (text containing dollar amount, terminal_id, and merchant_id).
            Activities:"
            """;
    private final String[] levelOptions = new String[]{"low", "medium", "high", "critical"};
    private final  Map<String,String> alertSeverityRulesMap =
             Map.of("multi_terminal_1m", "Same account used on more than 1 terminal_id within 1 minute (critical)",
                            "multi_terminal_5m", "Same account used on more than 1 terminal_id between 1 and 5 minutes (high)",
                            "micro_transactions", "Series of very small transactions such as $0.01 or $1.00 in rapid succession (high)",
                            "merch_5555_high", "Merchant transaction with amount greater than $100 (high)",
                            "merch_5555_low", "Merchant transaction with amount less than $10 (low)",
                            "none", "No fraud rule violated");
    private final static String isFraudPrompt = """
                                    Is any fraud rule violated? Answer yes if the same account used 2 or more different terminal_ids within 5 minutes, \
                                    OR made 3 or more payments of $1.00 or less within 2 minutes, \
                                    OR made a MERCH_5555 payment under $10 or over $100.""";
    private final TextFormatter formatter = Text.format();

    public DecisionModelFraudInference(@Qualifier("ollamaDecisionModel") DecisionModel decisionModel) {
        this.decisionModel = decisionModel;
    }

    private static String formatActivities(List<Activity> activities) {
        return activities.stream()
                .map(a -> "- time: %s | account: %s | %s".formatted(a.time(), a.account(), a.activity()))
                .collect(java.util.stream.Collectors.joining("\n"));
    }

    @Override
    public List<Alert> determineAlert(List<Activity> listOfActivities) {

            var prompt = DecisionPrompt.builder()
                    .text(fraudPrompt + formatActivities(listOfActivities))
                    .question("is_fraud", YesNoQuestion.builder()
                            .text(isFraudPrompt)
                            .whenYes("Fraud: at least one fraud rule is violated.")
                            .whenNo("Not fraud: no fraud rule is violated.")
                            .build())
                    .question("level", ScoreQuestion.of(
                            "What is the alert severity level based on the rules?",
                            levelOptions))
                    .question("rule_triggered", ChoiceQuestion.builder()
                            .text("Which fraud rule explains this alert?")
                            .options(alertSeverityRulesMap)
                            .build())
                    .build();

        var response = decisionModel.call(prompt);
        log.info("Decision response is {}", response);

        // Apply probability thresholds before acting on the decision
        if (!response.getYesNo("is_fraud").isYes(0.75)) {
            return null;
        }

        var score = response.getScore("level");
        var nearLevel = score.getNearestLevel();

        var level = this.levelOptions[nearLevel];
        var ruleChoice = response.getChoice("rule_triggered");
        var reason = alertSeverityRulesMap.get(ruleChoice.getValue());
        Double confidence = response.getChoice("rule_triggered").getProbability();

        var time = formatter.formatDate(LocalDateTime.now(), "HH:mm");

        String account = listOfActivities.stream().findFirst().get().account();
        return List.of(Alert.builder()
                        .level(level)
                        .time(time)
                        .account(account)
                        .event(reason).build()
                );
    }
}

package io.cloudNativeData.alarm.source.service.ai.impl;

import io.cloudNativeData.fraud.domains.Activity;
import nyla.solutions.core.util.Text;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles({"llmModel", "ollama"})
@EnabledIfSystemProperty(named = "INT_TEST", matches = "true")
@EnabledIfEnvironmentVariable(named = "INT_TEST", matches = "true")
class LlmModelFraudInferenceTest {


    @Autowired
    private LlmModelFraudInference subject;

    @Test
    void determineAlert() {
        var generator = Text.generator();

        // Matches all three fraud rules for the same account:
        // 1) 3 distinct terminal_ids within 5 minutes (actually within 30 seconds)
        // 2) 3 micro-transactions ($0.01 - $1.00) within 2 minutes
        // 3) MERCH_5555 with an amount less than $10.00
        var account = "ACC_4410";
        List<Activity> activities = List.of(
                Activity.builder()
                        .id(generator.generateId())
                        .account(account)
                        .time("12:00:00 AM")
                        .activity("Payment $1.00 | account: ACC_4410 | terminal_id: TERM_9 | merchant_id: MERCH_5555")
                        .build(),
                Activity.builder()
                        .id(generator.generateId())
                        .account(account)
                        .time("12:00:15 AM")
                        .activity("Payment $1.00 | account: ACC_4410 | terminal_id: TERM_10 | merchant_id: MERCH_5555")
                        .build(),
                Activity.builder()
                        .id(generator.generateId())
                        .account(account)
                        .time("12:00:30 AM")
                        .activity("Payment $1.00 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555")
                        .build(),
                Activity.builder()
                        .id(generator.generateId())
                        .account(account)
                        .time("12:01:30 AM")
                        .activity("Payment $0.01 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555")
                        .build(),
                Activity.builder()
                        .id(generator.generateId())
                        .account(account)
                        .time("12:05:30 AM")
                        .activity("Payment $0.51 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555")
                        .build()
        );
        var actual =  subject.determineAlert(activities);

        assertThat(actual).isNotEmpty();
    }
}
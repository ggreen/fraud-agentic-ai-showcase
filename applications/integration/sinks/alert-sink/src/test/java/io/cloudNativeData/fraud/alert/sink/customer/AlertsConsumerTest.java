package io.cloudNativeData.fraud.alert.sink.customer;

import io.cloudNativeData.fraud.alert.sink.repository.AlertRepository;
import io.cloudNativeData.fraud.domains.Alert;
import nyla.solutions.core.patterns.creational.generator.JavaBeanGeneratorCreator;
import nyla.solutions.core.util.text.TextGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AlertsConsumerTest {

    private final Alert alert = JavaBeanGeneratorCreator.of(Alert.class).create();
    private AlertsConsumer subject;
    @Mock
    private AlertRepository repository;

    @Mock
    private TextGenerator textGenerator;

    @BeforeEach
    void setUp() {
        subject = new AlertsConsumer(repository,textGenerator);
    }

    @Test
    void given_alerts_when_accept_then_saveAll() {

        subject.accept(alert);

        verify(repository).save(any(Alert.class));
    }

    @Test
    void must_generate_id() {

        var alert = Alert.builder()
                .event("something")
                .time("something")
                .account("something")
                .build();

        subject.accept(alert);

        verify(textGenerator).generateId();
    }

    @Test
    void generateAlertWith_Id() {

        var id = "generateAlertWith_Id";

        var alert = Alert.builder()
                .event("somethingEvent")
                .time("somethingTime")
                .level("somethingLevel")
                .account("somethingAccount")
                .build();

        Alert expected = Alert.builder()
                .event(alert.event())
                .time(alert.time())
                .level(alert.level())
                .account(alert.account())
                .id(id)
                .build();

        var actual = subject.generateWithId(alert,id);

        assertThat(actual).isEqualTo(expected);
    }
}
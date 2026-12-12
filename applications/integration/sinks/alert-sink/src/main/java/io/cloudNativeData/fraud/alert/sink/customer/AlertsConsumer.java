package io.cloudNativeData.fraud.alert.sink.customer;

import io.cloudNativeData.fraud.alert.sink.repository.AlertRepository;
import io.cloudNativeData.fraud.domains.Alert;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nyla.solutions.core.util.text.TextGenerator;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
@Slf4j
public class AlertsConsumer implements Consumer<Alert> {

    private final AlertRepository repository;
    private final TextGenerator generator;

    @Override
    public void accept(Alert alert) {
      log.info("Received alert:{} ", alert);

      if(alert.id() == null || alert.id().isBlank()) {
          var id = generator.generateId();

          log.info("Generated alert:{} ", id);
          alert = generateWithId(alert, id);
      }

      log.info("Saving alert:{} ", alert);

      repository.save(alert);
    }

    protected Alert generateWithId(Alert alert, String id) {
        return Alert.builder()
                .id(id)
                .account(alert.account())
                .time(alert.time())
                .level(alert.level())
                .event(alert.event())
                .build();
    }
}

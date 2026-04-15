package org.darthyk.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.darthyk.entity.OutboxEvent;
import org.darthyk.repository.OutboxEventRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

import static org.darthyk.configuration.KafkaTopicConfig.PAYMENT_COMPLETED_TOPIC;

@Component
@RequiredArgsConstructor
@Slf4j
public class Publisher {

    private final OutboxEventRepository eventRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 5000)
    public void publishCreatedEvents() {
        List<OutboxEvent> allByStatusCreated = eventRepository.findAllByStatusCreated(Pageable.ofSize(50));
        if (allByStatusCreated.isEmpty()) {
            return;
        }
        for (OutboxEvent event : allByStatusCreated) {
            try {
                kafkaTemplate.send(PAYMENT_COMPLETED_TOPIC, event.getId().toString(), event.getPayload()).get();
                kafkaTemplate.send(PAYMENT_COMPLETED_TOPIC, event.getId().toString(), event.getPayload()).get();
                event.setStatus(OutboxEvent.EventStatus.PUBLISHED);
                eventRepository.save(event);
            } catch (Exception e) {
                log.error("Could not publish event {}, will try later", event.getId());
            }
        }
    }
}

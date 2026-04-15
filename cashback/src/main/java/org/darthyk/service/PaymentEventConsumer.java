package org.darthyk.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.darthyk.dto.PaymentEvent;
import org.darthyk.entity.ProcessedPayment;
import org.darthyk.repository.ProcessedPaymentRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentEventConsumer {

    private final ProcessedPaymentRepository paymentRepository;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "payment-completed", groupId = "cashback-consumer-group")
    public void processCashback(@Payload PaymentEvent event, @Header(KafkaHeaders.RECEIVED_KEY) UUID idempotenceKey,
                                Acknowledgment ack) {
        log.info("Got event {}: {}", idempotenceKey, event);

        try {
            if (paymentRepository.existsById(idempotenceKey)) {
                log.info("Payment with ID {} has been already processed", idempotenceKey);
            } else {
                log.info("Received new payment event {}", idempotenceKey);
                ProcessedPayment payment = new ProcessedPayment();
                payment.setId(idempotenceKey);
                payment.setPayload(objectMapper.writeValueAsString(event));
                paymentRepository.save(payment);
            }
            ack.acknowledge();
        } catch (Exception e) {
            log.info("Lol got exception: {}", e.getLocalizedMessage());
        }

    }
}

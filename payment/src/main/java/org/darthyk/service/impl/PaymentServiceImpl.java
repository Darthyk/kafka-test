package org.darthyk.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.darthyk.dto.PaymentCompleted;
import org.darthyk.entity.OutboxEvent;
import org.darthyk.entity.Payment;
import org.darthyk.repository.OutboxEventRepository;
import org.darthyk.repository.PaymentRepository;
import org.darthyk.service.PaymentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public void processPayment(PaymentCompleted paymentCompleted) {
        Payment payment = new Payment();
        payment.setAmount(paymentCompleted.amount());
        payment.setUserEmail(paymentCompleted.userEmail());
        paymentRepository.save(payment);

        OutboxEvent event = new OutboxEvent();
        try {
            event.setPayload(objectMapper.writeValueAsString(paymentCompleted));
            event.setCreatedAt(LocalDateTime.now());
            event.setStatus(OutboxEvent.EventStatus.CREATED);
            outboxEventRepository.save(event);
        } catch (JsonProcessingException e) {
            log.error("Could not map payment object {}", paymentCompleted);
        }
    }
}

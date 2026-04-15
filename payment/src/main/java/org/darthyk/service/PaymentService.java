package org.darthyk.service;

import org.darthyk.dto.PaymentCompleted;

public interface PaymentService {
    void processPayment(PaymentCompleted paymentCompleted);
}

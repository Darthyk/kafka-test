package org.darthyk.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentCompleted(BigDecimal amount, LocalDateTime date, String userEmail) {
}

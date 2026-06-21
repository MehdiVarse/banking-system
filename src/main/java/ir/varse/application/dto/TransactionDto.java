package ir.varse.application.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record TransactionDto(
        String id,
        String type,
        BigDecimal amount,
        String currency,
        Instant occurredAt) {
}
package ir.varse.application.dto;

import java.math.BigDecimal;
import java.util.List;

public record AccountDto(
        String id,
        String ownerName,
        BigDecimal balance,
        String currency,
        List<TransactionDto> transactions) {
}
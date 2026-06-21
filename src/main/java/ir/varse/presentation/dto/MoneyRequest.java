package ir.varse.presentation.dto;

import java.math.BigDecimal;

public record MoneyRequest(BigDecimal amount, String currencyCode) {
}

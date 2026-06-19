package ir.varse.domain.event;

import ir.varse.domain.model.AccountId;
import ir.varse.domain.model.Money;

import java.time.Instant;

public record MoneyWithdrawn(AccountId accountId, Money amount, Instant occurredAt)
        implements DomainEvent {
}
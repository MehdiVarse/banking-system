package ir.varse.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Transaction {

    private final UUID id;
    private final TransactionType type;
    private final Money amount;
    private final Instant occurredAt;

    private Transaction(UUID id, TransactionType type, Money amount, Instant occurredAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.type = Objects.requireNonNull(type, "type must not be null");
        this.amount = Objects.requireNonNull(amount, "amount must not be null");
        this.occurredAt = Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    }

    public static Transaction deposit(Money amount, Instant occurredAt) {
        return new Transaction(UUID.randomUUID(), TransactionType.DEPOSIT, amount, occurredAt);
    }

    public static Transaction withdrawal(Money amount, Instant occurredAt) {
        return new Transaction(UUID.randomUUID(), TransactionType.WITHDRAWAL, amount, occurredAt);
    }

    public static Transaction reconstitute(UUID id, TransactionType type, Money amount, Instant occurredAt) {
        return new Transaction(id, type, amount, occurredAt);
    }

    public UUID id() {
        return id;
    }

    public TransactionType type() {
        return type;
    }

    public Money amount() {
        return amount;
    }

    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction that)) return false;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Transaction{id=%s, type=%s, amount=%s, occurredAt=%s}"
                .formatted(id, type, amount, occurredAt);
    }
}
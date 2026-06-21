package ir.varse.infrastructure.persistence;

import ir.varse.domain.model.TransactionType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class JpaTransactionEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionType type;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(name = "occurred_at", nullable = false)
    private Instant occurredAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private JpaAccountEntity account;

    protected JpaTransactionEntity() {
    }

    public JpaTransactionEntity(UUID id, TransactionType type, BigDecimal amount, String currency,
                                Instant occurredAt, JpaAccountEntity account) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.currency = currency;
        this.occurredAt = occurredAt;
        this.account = account;
    }

    public UUID getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public JpaAccountEntity getAccount() {
        return account;
    }

    public void setAccount(JpaAccountEntity account) {
        this.account = account;
    }
}
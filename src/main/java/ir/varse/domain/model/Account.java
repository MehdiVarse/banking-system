package ir.varse.domain.model;

import ir.varse.domain.event.DomainEvent;
import ir.varse.domain.event.MoneyDeposited;
import ir.varse.domain.event.MoneyWithdrawn;
import ir.varse.domain.exception.InsufficientFundsException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.List;
import java.util.Objects;

public class Account {

    private final AccountId id;
    private final String ownerName;
    private Money balance;
    private final List<Transaction> transactions;
    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private Account(AccountId id, String ownerName, Money balance, List<Transaction> transactions) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.ownerName = requireOwnerName(ownerName);
        this.balance = Objects.requireNonNull(balance, "balance must not be null");
        this.transactions = new ArrayList<>(Objects.requireNonNull(transactions, "transactions must not be null"));
    }

    public static Account open(String ownerName, Currency currency) {
        return new Account(AccountId.newId(), ownerName, Money.zero(currency), new ArrayList<>());
    }

    public static Account reconstitute(AccountId id, String ownerName, Money balance,
                                       List<Transaction> transactions) {
        return new Account(id, ownerName, balance, transactions);
    }

    public void deposit(Money amount) {
        requirePositive(amount);
        Instant now = Instant.now();
        this.balance = this.balance.add(amount);
        this.transactions.add(Transaction.deposit(amount, now));
        this.domainEvents.add(new MoneyDeposited(id, amount, now));
    }

    public void withdraw(Money amount) {
        requirePositive(amount);
        if (amount.isGreaterThan(balance)) {
            throw new InsufficientFundsException(id, balance, amount);
        }
        Instant now = Instant.now();
        this.balance = this.balance.subtract(amount);
        this.transactions.add(Transaction.withdrawal(amount, now));
        this.domainEvents.add(new MoneyWithdrawn(id, amount, now));
    }

    public List<DomainEvent> pullDomainEvents() {
        List<DomainEvent> pending = List.copyOf(domainEvents);
        domainEvents.clear();
        return pending;
    }

    public AccountId id() {
        return id;
    }

    public String ownerName() {
        return ownerName;
    }

    public Money balance() {
        return balance;
    }

    public List<Transaction> transactions() {
        return Collections.unmodifiableList(transactions);
    }

    private static void requirePositive(Money amount) {
        Objects.requireNonNull(amount, "amount must not be null");
        if (!amount.isPositive()) {
            throw new IllegalArgumentException("Amount must be positive, was: " + amount);
        }
    }

    private static String requireOwnerName(String ownerName) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("ownerName must not be blank");
        }
        return ownerName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account account)) return false;
        return id.equals(account.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
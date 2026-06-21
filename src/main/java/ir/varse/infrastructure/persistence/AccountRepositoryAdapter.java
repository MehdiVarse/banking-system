package ir.varse.infrastructure.persistence;

import ir.varse.domain.model.Account;
import ir.varse.domain.model.AccountId;
import ir.varse.domain.model.Money;
import ir.varse.domain.model.Transaction;
import ir.varse.domain.repository.AccountRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountRepositoryAdapter implements AccountRepository {

    private final SpringDataAccountRepository jpaRepository;

    public AccountRepositoryAdapter(SpringDataAccountRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Account save(Account account) {
        JpaAccountEntity entity = jpaRepository.findById(account.id().value())
                .orElseGet(() -> new JpaAccountEntity(
                        account.id().value(),
                        account.ownerName(),
                        account.balance().amount(),
                        account.balance().currency().getCurrencyCode()));

        entity.setBalance(account.balance().amount());
        entity.replaceTransactions(toEntities(account));

        return toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<Account> findById(AccountId id) {
        return jpaRepository.findById(id.value()).map(AccountRepositoryAdapter::toDomain);
    }

    private static List<JpaTransactionEntity> toEntities(Account account) {
        String currency = account.balance().currency().getCurrencyCode();
        return account.transactions().stream()
                .map(transaction -> new JpaTransactionEntity(
                        transaction.id(),
                        transaction.type(),
                        transaction.amount().amount(),
                        transaction.amount().currency().getCurrencyCode(),
                        transaction.occurredAt(),
                        null))
                .toList();
    }

    private static Account toDomain(JpaAccountEntity entity) {
        List<Transaction> transactions = entity.getTransactions().stream()
                .map(t -> Transaction.reconstitute(
                        t.getId(),
                        t.getType(),
                        Money.of(t.getAmount(), t.getCurrency()),
                        t.getOccurredAt()))
                .toList();

        return Account.reconstitute(
                AccountId.of(entity.getId()),
                entity.getOwnerName(),
                Money.of(entity.getBalance(), entity.getCurrency()),
                transactions);
    }
}

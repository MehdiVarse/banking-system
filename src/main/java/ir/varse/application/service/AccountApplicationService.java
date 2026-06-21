package ir.varse.application.service;

import ir.varse.application.dto.AccountDto;
import ir.varse.application.dto.TransactionDto;
import ir.varse.domain.exception.AccountNotFoundException;
import ir.varse.domain.model.Account;
import ir.varse.domain.model.AccountId;
import ir.varse.domain.model.Money;
import ir.varse.domain.model.Transaction;
import ir.varse.domain.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

@Service
public class AccountApplicationService {

    private final AccountRepository accountRepository;

    public AccountApplicationService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountDto createAccount(String ownerName, String currencyCode) {
        Account account = Account.open(ownerName, Currency.getInstance(currencyCode));
        return toDto(accountRepository.save(account));
    }

    @Transactional
    public AccountDto deposit(String accountId, BigDecimal amount, String currencyCode) {
        Account account = loadAccount(accountId);
        account.deposit(Money.of(amount, currencyCode));
        return toDto(accountRepository.save(account));
    }

    @Transactional
    public AccountDto withdraw(String accountId, BigDecimal amount, String currencyCode) {
        Account account = loadAccount(accountId);
        account.withdraw(Money.of(amount, currencyCode));
        return toDto(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public AccountDto getAccount(String accountId) {
        return toDto(loadAccount(accountId));
    }

    private Account loadAccount(String accountId) {
        AccountId id = AccountId.of(accountId);
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    private static AccountDto toDto(Account account) {
        List<TransactionDto> transactions = account.transactions().stream()
                .map(AccountApplicationService::toDto)
                .toList();
        return new AccountDto(
                account.id().toString(),
                account.ownerName(),
                account.balance().amount(),
                account.balance().currency().getCurrencyCode(),
                transactions);
    }

    private static TransactionDto toDto(Transaction transaction) {
        return new TransactionDto(
                transaction.id().toString(),
                transaction.type().name(),
                transaction.amount().amount(),
                transaction.amount().currency().getCurrencyCode(),
                transaction.occurredAt());
    }
}
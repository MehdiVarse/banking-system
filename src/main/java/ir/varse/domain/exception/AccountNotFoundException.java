package ir.varse.domain.exception;

import ir.varse.domain.model.AccountId;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(AccountId accountId) {
        super("Account not found: %s".formatted(accountId));
    }
}
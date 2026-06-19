package ir.varse.domain.exception;

import ir.varse.domain.model.AccountId;
import ir.varse.domain.model.Money;

public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(AccountId accountId, Money balance, Money requested) {
        super("Account %s has insufficient funds: balance=%s, requested=%s"
                .formatted(accountId, balance, requested));
    }
}
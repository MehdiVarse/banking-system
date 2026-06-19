package ir.varse.domain.repository;

import ir.varse.domain.model.Account;
import ir.varse.domain.model.AccountId;

import java.util.Optional;

public interface AccountRepository {

    Account save(Account account);

    Optional<Account> findById(AccountId id);
}
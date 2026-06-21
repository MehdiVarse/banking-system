package ir.varse.presentation;

import ir.varse.application.dto.AccountDto;
import ir.varse.application.service.AccountApplicationService;
import ir.varse.presentation.dto.CreateAccountRequest;
import ir.varse.presentation.dto.MoneyRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountApplicationService accountService;

    public AccountController(AccountApplicationService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountDto> create(@RequestBody CreateAccountRequest request) {
        AccountDto account = accountService.createAccount(request.ownerName(), request.currencyCode());
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @PostMapping("/{id}/deposit")
    public AccountDto deposit(@PathVariable String id, @RequestBody MoneyRequest request) {
        return accountService.deposit(id, request.amount(), request.currencyCode());
    }

    @PostMapping("/{id}/withdraw")
    public AccountDto withdraw(@PathVariable String id, @RequestBody MoneyRequest request) {
        return accountService.withdraw(id, request.amount(), request.currencyCode());
    }

    @GetMapping("/{id}")
    public AccountDto get(@PathVariable String id) {
        return accountService.getAccount(id);
    }
}

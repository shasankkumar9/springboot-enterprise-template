package dev.shasank.template.service;

import dev.shasank.template.dto.AccountResponse;
import dev.shasank.template.dto.CreateAccountRequest;
import dev.shasank.template.dto.UpdateAccountRequest;
import dev.shasank.template.entity.Account;
import dev.shasank.template.exception.ResourceNotFoundException;
import dev.shasank.template.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::toAccountResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found for id: " + id));

        return toAccountResponse(account);
    }

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {
        ensureEmailIsUniqueForCreate(request.email());

        Account account = new Account(normalize(request.name()), normalize(request.email()), normalize(request.displayName()));
        Account savedAccount = accountRepository.save(account);
        return toAccountResponse(savedAccount);
    }

    @Transactional
    public AccountResponse updateAccount(Long id, UpdateAccountRequest request) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found for id: " + id));

        ensureEmailIsUniqueForUpdate(request.email(), id);

        account.update(normalize(request.name()), normalize(request.email()), normalize(request.displayName()));
        Account savedAccount = accountRepository.save(account);
        return toAccountResponse(savedAccount);
    }

    @Transactional
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new ResourceNotFoundException("Account not found for id: " + id);
        }

        accountRepository.deleteById(id);
    }

    private void ensureEmailIsUniqueForCreate(String email) {
        String normalizedEmail = normalize(email);
        if (accountRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Account email already exists: " + normalizedEmail);
        }
    }

    private void ensureEmailIsUniqueForUpdate(String email, Long id) {
        String normalizedEmail = normalize(email);
        if (accountRepository.existsByEmailAndIdNot(normalizedEmail, id)) {
            throw new IllegalArgumentException("Account email already exists: " + normalizedEmail);
        }
    }

    private String normalize(String value) {
        return value.trim();
    }

    private AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getName(),
                account.getEmail(),
                account.getDisplayName());
    }
}

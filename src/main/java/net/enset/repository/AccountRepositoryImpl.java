package net.enset.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.enset.builder.BankDirector;
import net.enset.model.AccountStatus;
import net.enset.model.AccountType;
import net.enset.model.BankAccount;

public class AccountRepositoryImpl implements AccountRepository {
    private final Map<Long, BankAccount> bankAccounts = new HashMap<>();
    private long accountsCount;

    @Override
    public BankAccount save(BankAccount account) {
        Long accountId = ++accountsCount;
        account.setAccountId(accountId);
        bankAccounts.put(accountId, account);
        return account;
    }

    @Override
    public List<BankAccount> findAll() {
        return bankAccounts.values().stream().toList();
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        return Optional.ofNullable(bankAccounts.get(id));
    }

    @Override
    public List<BankAccount> search(Predicate<BankAccount> predicate) {
        return bankAccounts.values().stream().filter(predicate).toList();
    }

    @Override
    public BankAccount update(BankAccount account) {
        bankAccounts.put(account.getAccountId(), account);
        return account;
    }

    @Override
    public void deleteById(Long id) {
        bankAccounts.remove(id);
    }

    @Override
    public void populateData() {
        for (int i = 0; i < 10; i++) {
            BankAccount account = BankDirector.accountBuilder()
                    .balance(10_000 + Math.random() * 90_000)
                    .currency(Math.random() > 0.5 ? "MAD" : "USD")
                    .type(Math.random() > 0.5 ? AccountType.CURRENT_ACCOUNT : AccountType.SAVING_ACCOUNT)
                    .status(Math.random() > 0.5 ? AccountStatus.CREATED : AccountStatus.ACTIVATED)
                    .build();
            save(account);
        }
    }
}

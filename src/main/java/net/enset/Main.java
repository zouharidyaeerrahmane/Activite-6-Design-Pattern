package net.enset;

import net.enset.builder.BankDirector;
import net.enset.model.AccountStatus;
import net.enset.model.AccountType;
import net.enset.model.BankAccount;
import net.enset.repository.AccountRepository;
import net.enset.repository.AccountRepositoryImpl;
import net.enset.util.JsonSerializer;

public class Main {
    public static void main(String[] args) {
        AccountRepository repository = AccountRepositoryImpl.getInstance();
        AccountRepository repository2 = AccountRepositoryImpl.getInstance();
        System.out.println("Meme instance : " + (repository == repository2));
        JsonSerializer<BankAccount> serializer = new JsonSerializer<>();
        repository.populateData();

        System.out.println("=== Liste des comptes ===");
        repository.findAll().stream().map(serializer::toJson).forEach(System.out::println);

        System.out.println("=== Recherche par identifiant ===");
        BankAccount account = repository.findById(1L).orElse(null);
        if (account != null) {
            System.out.println(serializer.toJson(account));
        }

        System.out.println("=== Comptes courants actives en MAD ===");
        repository.search(bankAccount ->
                        bankAccount.getType() == AccountType.CURRENT_ACCOUNT
                                && bankAccount.getStatus() == AccountStatus.ACTIVATED
                                && "MAD".equals(bankAccount.getCurrency()))
                .stream().map(serializer::toJson).forEach(System.out::println);

        BankAccount saved = repository.save(BankDirector.accountBuilder()
                .balance(30_000)
                .currency("MAD")
                .type(AccountType.CURRENT_ACCOUNT)
                .status(AccountStatus.ACTIVATED)
                .build());
        System.out.println("Compte cree : " + saved.getAccountId());
        saved.setBalance(35_000);
        repository.update(saved);
        System.out.println("Solde apres modification : "
                + repository.findById(saved.getAccountId()).orElseThrow().getBalance());
        repository.deleteById(saved.getAccountId());
        System.out.println("Recherche apres suppression : " + repository.findById(saved.getAccountId()));
    }
}

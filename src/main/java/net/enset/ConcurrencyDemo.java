package net.enset;

import java.util.ArrayList;
import java.util.List;
import net.enset.model.BankAccount;
import net.enset.repository.AccountRepository;
import net.enset.repository.AccountRepositoryImpl;
import net.enset.util.JsonSerializer;

public class ConcurrencyDemo {
    public static void main(String[] args) throws InterruptedException {
        AccountRepository repository = AccountRepositoryImpl.getInstance();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            Thread thread = new Thread(repository::populateData);
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        List<BankAccount> accounts = repository.findAll();
        JsonSerializer<BankAccount> serializer = new JsonSerializer<>();
        accounts.stream().map(serializer::toJson).forEach(System.out::println);
        System.out.println("Nombre de comptes : " + accounts.size());
        System.out.println("Dernier identifiant : "
                + accounts.stream().mapToLong(BankAccount::getAccountId).max().orElse(0));
    }
}

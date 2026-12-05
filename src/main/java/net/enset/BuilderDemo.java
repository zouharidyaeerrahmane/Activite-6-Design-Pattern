package net.enset;

import net.enset.builder.BankDirector;
import net.enset.model.AccountStatus;
import net.enset.model.AccountType;
import net.enset.model.BankAccount;
import net.enset.util.JsonSerializer;

public class BuilderDemo {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(
                1L, 25_000, "MAD", AccountType.CURRENT_ACCOUNT, AccountStatus.ACTIVATED);

        BankAccount account2 = new BankAccount();
        account2.setAccountId(1L);
        account2.setBalance(25_000);
        account2.setCurrency("MAD");
        account2.setType(AccountType.CURRENT_ACCOUNT);
        account2.setStatus(AccountStatus.ACTIVATED);

        BankAccount account3 = BankDirector.accountBuilder()
                .accountId(1L)
                .balance(25_000)
                .currency("MAD")
                .type(AccountType.CURRENT_ACCOUNT)
                .status(AccountStatus.ACTIVATED)
                .build();

        System.out.println("Constructeur : " + account1);
        System.out.println("Setters      : " + account2);
        System.out.println("Builder, en JSON :");
        System.out.println(new JsonSerializer<BankAccount>().toJson(account3));
    }
}

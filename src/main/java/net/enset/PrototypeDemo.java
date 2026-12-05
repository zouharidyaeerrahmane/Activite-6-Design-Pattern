package net.enset;

import net.enset.model.AccountStatus;
import net.enset.model.AccountType;
import net.enset.model.BankAccount;
import net.enset.model.Customer;
import net.enset.util.JsonSerializer;

public class PrototypeDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        BankAccount account1 = new BankAccount();
        account1.setAccountId(1L);
        account1.setBalance(6_000);
        account1.setCurrency("MAD");
        account1.setType(AccountType.SAVING_ACCOUNT);
        account1.setStatus(AccountStatus.ACTIVATED);
        account1.setCustomer(new Customer(1L, "Hassan"));

        BankAccount account2 = account1.clone();
        BankAccount alias = account1;
        System.out.println("Original == alias : " + (account1 == alias));
        System.out.println("Original == clone : " + (account1 == account2));
        System.out.println("Meme client : " + (account1.getCustomer() == account2.getCustomer()));

        account1.setBalance(88_888);
        account1.setCurrency("USD");
        account1.getCustomer().setName("Hassan modifie");

        JsonSerializer<BankAccount> serializer = new JsonSerializer<>();
        System.out.println("Original apres modification :");
        System.out.println(serializer.toJson(account1));
        System.out.println("Clone inchange :");
        System.out.println(serializer.toJson(account2));
    }
}

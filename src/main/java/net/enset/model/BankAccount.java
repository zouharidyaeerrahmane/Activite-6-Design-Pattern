package net.enset.model;

public class BankAccount implements Cloneable {
    private Long accountId;
    private double balance;
    private String currency;
    private AccountType type;
    private AccountStatus status;
    private Customer customer;

    public BankAccount() {
    }

    public BankAccount(Long accountId, double balance, String currency,
                       AccountType type, AccountStatus status) {
        this.accountId = accountId;
        this.balance = balance;
        this.currency = currency;
        this.type = type;
        this.status = status;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public BankAccount clone() throws CloneNotSupportedException {
        BankAccount copy = (BankAccount) super.clone();
        if (customer != null) {
            copy.customer = customer.clone();
        }
        return copy;
    }

    @Override
    public String toString() {
        return "BankAccount{accountId=" + accountId + ", balance=" + balance
                + ", currency='" + currency + "', type=" + type + ", status=" + status
                + ", customer=" + customer + "}";
    }

    public static class AccountBuilder {
        private final BankAccount bankAccount = new BankAccount();

        public AccountBuilder accountId(Long accountId) {
            bankAccount.accountId = accountId;
            return this;
        }

        public AccountBuilder balance(double balance) {
            bankAccount.balance = balance;
            return this;
        }

        public AccountBuilder currency(String currency) {
            bankAccount.currency = currency;
            return this;
        }

        public AccountBuilder type(AccountType type) {
            bankAccount.type = type;
            return this;
        }

        public AccountBuilder status(AccountStatus status) {
            bankAccount.status = status;
            return this;
        }

        public BankAccount build() {
            return bankAccount;
        }
    }
}

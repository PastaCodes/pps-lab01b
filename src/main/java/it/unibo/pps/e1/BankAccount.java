package it.unibo.pps.e1;

public interface BankAccount {

    static BankAccount openAccount(final Plan plan) {
        return new BankAccountImpl(plan);
    }

    int getBalance();

    void deposit(int amount);

    void withdraw(int amount);

}

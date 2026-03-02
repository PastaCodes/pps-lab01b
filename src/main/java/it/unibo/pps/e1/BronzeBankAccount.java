package it.unibo.pps.e1;

public class BronzeBankAccount implements BankAccount {

    private final BankAccount base;

    public BronzeBankAccount(BankAccount base) {
        this.base = base;
    }

    public int getBalance() {
        return base.getBalance();
    }

    public void deposit(int amount) {
        base.deposit(amount);
    }

    public void withdraw(int amount) {
        if (this.getBalance() < amount){
            throw new IllegalStateException();
        }
        base.withdraw(amount + (amount < 100 ? 0 : 1));
    }
}

package it.unibo.pps.e1;

public class GoldBankAccount implements BankAccount {

    private final BankAccount base;

    public GoldBankAccount(BankAccount base) {
        this.base = base;
    }

    public int getBalance() {
        return base.getBalance();
    }

    public void deposit(int amount) {
        base.deposit(amount);
    }

    public void withdraw(int amount) {
        if (this.getBalance() - amount < -500){
            throw new IllegalStateException();
        }
        base.withdraw(amount);
    }
}

package it.unibo.pps.e1;

public class BankAccount {

    private final Plan plan;
    private int balance = 0;

    public BankAccount(final Plan plan) {
        this.plan = plan;
    }

    public int getBalance() {
        return this.balance;
    }

    public void deposit(final int amount) {
        this.balance += amount;
    }

    private int calculateBalanceAfterWithdraw(final int withdrawAmount) {
        int fee = this.plan.feePolicy().calculateFee(withdrawAmount);
        return this.balance - withdrawAmount - fee;
    }

    private boolean checkBalance(final int balance) {
        return balance >= this.plan.overdraftPolicy().minimumBalance();
    }

    public void withdraw(final int amount) {
        int resultingBalance = calculateBalanceAfterWithdraw(amount);
        if (!checkBalance(resultingBalance)) {
            throw new IllegalStateException();
        }
        this.balance = resultingBalance;
    }
}

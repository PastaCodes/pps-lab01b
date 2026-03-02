package it.unibo.pps.e1;

public class SimpleOverdraftPolicy implements OverdraftPolicy {

    private final int minimumBalance;

    public SimpleOverdraftPolicy(final int minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    @Override
    public int minimumBalance() {
        return this.minimumBalance;
    }

}

package it.unibo.pps.e1;

public interface OverdraftPolicy {

    OverdraftPolicy NO_OVERDRAFT = () -> 0;

    int minimumBalance();

}

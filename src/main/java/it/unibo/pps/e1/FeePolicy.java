package it.unibo.pps.e1;

public interface FeePolicy {

    FeePolicy NO_FEE = (_) -> 0;

    int calculateFee(int withdrawAmount);

}

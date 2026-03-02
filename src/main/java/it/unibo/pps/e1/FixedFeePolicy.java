package it.unibo.pps.e1;

public class FixedFeePolicy implements FeePolicy {

    private final int fixedFee;

    public FixedFeePolicy(final int fixedFee) {
        this.fixedFee = fixedFee;
    }

    @Override
    public int calculateFee(int withdrawAmount) {
        return this.fixedFee;
    }

}

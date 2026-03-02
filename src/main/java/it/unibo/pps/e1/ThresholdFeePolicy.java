package it.unibo.pps.e1;

public class ThresholdFeePolicy implements FeePolicy {

    private final int threshold;
    private final int fee;

    public ThresholdFeePolicy(final int threshold, final int fee) {
        this.threshold = threshold;
        this.fee = fee;
    }

    @Override
    public int calculateFee(int withdrawAmount) {
        if (withdrawAmount < this.threshold) {
            return 0;
        }
        return this.fee;
    }
}

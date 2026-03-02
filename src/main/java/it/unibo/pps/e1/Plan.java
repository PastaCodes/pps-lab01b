package it.unibo.pps.e1;

public record Plan(
        FeePolicy feePolicy,
        OverdraftPolicy overdraftPolicy
) {

    public static final Plan BRONZE_PLAN = new Plan(
            new ThresholdFeePolicy(100, 1),
            OverdraftPolicy.NO_OVERDRAFT
    );

    public static final Plan SILVER_PLAN = new Plan(
            new FixedFeePolicy(1),
            OverdraftPolicy.NO_OVERDRAFT
    );

    public static final Plan GOLD_PLAN = new Plan(
            FeePolicy.NO_FEE,
            new SimpleOverdraftPolicy(-500)
    );

}

public abstract class MembershipPlan implements Billable {

    private final String planCode;
    private final String clientName;
    private final int months;
    private final double baseMonthlyFee;
    private final boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months,
                          double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    // Getters
    public String getPlanCode() { return planCode; }
    public String getClientName() { return clientName; }
    public int getMonths() { return months; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public boolean isAutoRenew() { return autoRenew; }

    // Abstract methods
    public abstract String getPlanType();

    @Override
    public abstract double calculateMonthlyNetPrice();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23;
    }

    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }

    public final void printSummary() {
        System.out.println("Plan: " + getPlanType() + " [" + planCode + "]");
        System.out.println("Client: " + clientName);
        System.out.println("Duration: " + months + " month(s)");
        System.out.printf("Monthly net:   %.2f PLN%n", calculateMonthlyNetPrice());
        System.out.printf("Monthly gross: %.2f PLN%n", calculateMonthlyGrossPrice());
        System.out.printf("Total net:     %.2f PLN%n", calculateTotalNetPrice());
    }

    @Override
    public String toString() {
        return String.format("MembershipPlan{planCode='%s', clientName='%s', months=%d, " +
                        "baseMonthlyFee=%.2f, autoRenew=%b}",
                planCode, clientName, months, baseMonthlyFee, autoRenew);
    }
}

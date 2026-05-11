public class CorporateWellnessPlan extends MembershipPlan implements RemoteAccess, Freezable {

    private final int employeeCount;
    private final int workshopsPerMonth;
    private final boolean onlineDashboard;

    public CorporateWellnessPlan(String planCode, String clientName, int months,
                                 double baseMonthlyFee, boolean autoRenew,
                                 int employeeCount, int workshopsPerMonth,
                                 boolean onlineDashboard) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.employeeCount = employeeCount;
        this.workshopsPerMonth = workshopsPerMonth;
        this.onlineDashboard = onlineDashboard;
    }

    @Override
    public String getPlanType() {
        return "Corporate Wellness";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double price = getBaseMonthlyFee();
        price += employeeCount * 18.0;
        price += workshopsPerMonth * 220.0;
        if (employeeCount >= 20) price *= 0.88;
        if (onlineDashboard) price += 80.0;
        return price;
    }

    @Override
    public boolean hasOnlineAccess() {
        return onlineDashboard;
    }

    @Override
    public boolean canFreeze() {
        return getMonths() >= 6 && workshopsPerMonth == 0;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                ", CorporateWellnessPlan{employeeCount=%d, workshopsPerMonth=%d, onlineDashboard=%b}",
                employeeCount, workshopsPerMonth, onlineDashboard);
    }
}

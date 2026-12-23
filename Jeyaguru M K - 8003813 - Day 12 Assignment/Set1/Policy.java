package Set1;

enum PolicyStatus {
    DRAFT, ACTIVE, LAPSED, CANCELLED
}

interface Reportable {
    String generateReport();
}

public abstract class Policy implements Reportable {
    private String policyNumber;
    protected String holderName;
    protected double baseAmount;
    protected PolicyStatus status;

    public Policy(String policyNumber, String holderName, double baseAmount, PolicyStatus status) {
        setPolicyNumber(policyNumber);
        this.holderName = holderName;
        this.baseAmount = baseAmount;
        this.status = status;
    }

    public String getPolicyNumber() { return policyNumber; }

    public void setPolicyNumber(String policyNumber) {
        if (policyNumber == null || !policyNumber.matches("POL-\\d{4,}")) {
            throw new IllegalArgumentException("Invalid Policy Number Must follow 'POL-XXXX'.");
        }
        this.policyNumber = policyNumber;
    }

    public PolicyStatus getStatus() { return status; }
    public void setStatus(PolicyStatus status) { this.status = status; }

    public abstract double calculatePremium();

    @Override
    public String generateReport() {
        return String.format("[%s] %-12s | Holder: %-10s | Status: %-9s | Premium: Rs.%.2f",
                policyNumber, this.getClass().getSimpleName(), holderName, status, calculatePremium());
    }
}

class MotorPolicy extends Policy {
    private int vehicleAge;

    public MotorPolicy(String policyNumber, String holderName, double baseAmount, PolicyStatus status, int vehicleAge) {
        super(policyNumber, holderName, baseAmount, status);
        this.vehicleAge = vehicleAge;
    }

    @Override
    public double calculatePremium() {
        return baseAmount + (baseAmount * 0.05 * vehicleAge);
    }
}

class HealthPolicy extends Policy {
    private int memberAge;
    private boolean hasPreExistingConditions;

    public HealthPolicy(String policyNumber, String holderName, double baseAmount, PolicyStatus status, int memberAge, boolean hasPreExistingConditions) {
        super(policyNumber, holderName, baseAmount, status);
        this.memberAge = memberAge;
        this.hasPreExistingConditions = hasPreExistingConditions;
    }

    @Override
    public double calculatePremium() {
        double premium = baseAmount;
        if (memberAge > 45) premium += baseAmount * 0.20;
        if (hasPreExistingConditions) premium += baseAmount * 0.15;
        return premium;
    }
}

class TravelPolicy extends Policy {
    private int tripDays;
    private boolean isInternational;

    public TravelPolicy(String policyNumber, String holderName, double baseAmount, PolicyStatus status, int tripDays, boolean isInternational) {
        super(policyNumber, holderName, baseAmount, status);
        this.tripDays = tripDays;
        this.isInternational = isInternational;
    }

    @Override
    public double calculatePremium() {
        double ratePerDay = isInternational ? 250.0 : 100.0;
        return baseAmount + (tripDays * ratePerDay);
    }
}

class HomePolicy extends Policy {
    private double propertyValue;

    public HomePolicy(String policyNumber, String holderName, double baseAmount, PolicyStatus status, double propertyValue) {
        super(policyNumber, holderName, baseAmount, status);
        this.propertyValue = propertyValue;
    }

    @Override
    public double calculatePremium() {
        return baseAmount + (propertyValue * 0.001);
    }
}

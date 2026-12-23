class Customer {
    private String customerId;
    private String name;
    private String licenseNumber;

    public Customer(String customerId, String name, String licenseNumber) {
        this.customerId = customerId;
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
}

class Rental {
    private String rentalId;
    private Vehicle vehicle;  
    private Customer customer;
    private int daysUsed;
    private int lateDays;

    public Rental(String rentalId, Vehicle vehicle, Customer customer, int daysUsed, int lateDays) {
        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.daysUsed = daysUsed;
        this.lateDays = lateDays;
    }

    public String getRentalId() { return rentalId; }
    public Vehicle getVehicle() { return vehicle; }
    public Customer getCustomer() { return customer; }
    public int getDaysUsed() { return daysUsed; }
    public int getLateDays() { return lateDays; }

    public double calculateRentalAmount() {
        return vehicle.getType().getDailyRate() * daysUsed;
    }
}

class BillingService {
    public double calculateTotalBill(Rental rental) {
        double baseAmount = rental.calculateRentalAmount();
        double lateFee = rental.getVehicle().lateFee(rental.getLateDays());
        double insuranceCost = 0.0;

        if (rental.getVehicle() instanceof Insurable) {
            Insurable insurableVehicle = (Insurable) rental.getVehicle();
            insuranceCost = insurableVehicle.calculateInsurance() * rental.getDaysUsed();
        }

        return baseAmount + lateFee + insuranceCost;
    }
}

class ReceiptPrinter {
    public void printReceipt(Rental rental, BillingService billingService) {
        Vehicle v = rental.getVehicle();
        Customer c = rental.getCustomer();

        System.out.println("--------------------------------------------------");
        System.out.println("Rental ID   : " + rental.getRentalId());
        System.out.println("Customer    : " + c.getName() + " (License: " + c.getLicenseNumber() + ")");
        System.out.println("Vehicle     : " + v.getModel() + " [" + v.getRegistrationNumber() + "] (" + v.getType() + ")");
        System.out.printf("Base Rental : Rs.%.2f (%d days @ Rs.%.2f/day)%n",
                rental.calculateRentalAmount(), rental.getDaysUsed(), v.getType().getDailyRate());
        System.out.printf("Late Fee    : Rs.%.2f (%d late days)%n",
                v.lateFee(rental.getLateDays()), rental.getLateDays());

        if (v instanceof Insurable) {
            Insurable ins = (Insurable) v;
            System.out.printf("Insurance   : Rs.%.2f (%s)%n",
                    ins.calculateInsurance() * rental.getDaysUsed(), ins.getCoverageDetails());
        } else {
            System.out.println("Insurance   : Not Applicable");
        }

        System.out.printf("TOTAL BILL  : Rs.%.2f%n", billingService.calculateTotalBill(rental));
        System.out.println("--------------------------------------------------");
    }
}

// Main Runner
public class RentalSystem {
    public static void main(String[] args) {
        Customer c1 = new Customer("CUST-01", "Arjun Kumar", "TN0120200012345");
        Customer c2 = new Customer("CUST-02", "Meera Nair", "TN0920190098765");

        Vehicle car = new Car("TN-01-AB-1234", "Hyundai Creta", false);
        Vehicle bike = new Bike("TN-09-CD-5678", "Royal Enfield Classic", 350);
        Vehicle van = new Van("TN-07-EF-9012", "Force Traveller", 1200);

        Rental r1 = new Rental("RNT-101", car, c1, 3, 1);  // 3 days, 1 day late
        Rental r2 = new Rental("RNT-102", bike, c2, 2, 0); // 2 days, on time
        Rental r3 = new Rental("RNT-103", van, c1, 4, 2);  // 4 days, 2 days late

        BillingService billing = new BillingService();
        ReceiptPrinter printer = new ReceiptPrinter();

        printer.printReceipt(r1, billing);
        printer.printReceipt(r2, billing);
        printer.printReceipt(r3, billing);
    }
}


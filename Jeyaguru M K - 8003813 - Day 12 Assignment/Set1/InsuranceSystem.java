package Set1;
public class InsuranceSystem {
    public static void main(String[] args) {
        System.out.println("POLICY INFORMATION");
        Policy[] policies = {
            new MotorPolicy("POL-1001", "Arjun", 5000, PolicyStatus.ACTIVE, 3),
            new HealthPolicy("POL-1002", "Priya", 8000, PolicyStatus.ACTIVE, 50, true),
            new TravelPolicy("POL-1003", "Karthik", 1500, PolicyStatus.DRAFT, 7, true),
            new MotorPolicy("POL-1004", "Divya", 4500, PolicyStatus.LAPSED, 1),
            new HealthPolicy("POL-1005", "Rohan", 7000, PolicyStatus.ACTIVE, 30, false),
            new TravelPolicy("POL-1006", "Sneha", 1000, PolicyStatus.CANCELLED, 4, false),
            new HomePolicy("POL-1007", "Vikram", 3000, PolicyStatus.ACTIVE, 5000000),
            new HomePolicy("POL-1008", "Ananya", 2500, PolicyStatus.ACTIVE, 3500000)
        };

        for (Policy p : policies) {
            System.out.println(p.generateReport());
        }

        System.out.println("MONTHLY PREMIUM BY REGION");
        String[] regions = {"Chennai", "Erode", "Madurai"};
        double[][] monthlyCollections = {
            {120000.50, 135000.00, 128000.75, 140000.00},
            {150000.00, 162000.25, 158000.00, 171000.50},
            {110000.00, 115000.00, 119000.00, 125000.00}
        };

        double grandTotal2D = 0;
        for (int i = 0; i < monthlyCollections.length; i++) {
            double regionTotal = 0;
            for (double val : monthlyCollections[i]) regionTotal += val;
            grandTotal2D += regionTotal;
            System.out.printf("%s Region Total: Rs.%.2f%n", regions[i], regionTotal);
        }
        System.out.printf("Overall Regional Total: Rs.%.2f%n", grandTotal2D);

        System.out.println("BRANCH COLLECTIONS");
        double[][] branchCollections = {
            {45000, 52000},
            {60000, 48000, 71000, 55000},
            {39000, 42000, 47000}
        };

        double grandTotalJagged = 0;
        for (int i = 0; i < branchCollections.length; i++) {
            double regionBranchTotal = 0;
            for (double val : branchCollections[i]) regionBranchTotal += val;
            grandTotalJagged += regionBranchTotal;
            System.out.printf("%s Region (%d branches) Total: Rs.%.2f%n",
                    regions[i], branchCollections[i].length, regionBranchTotal);
        }
        System.out.printf("Overall Branch Total: Rs.%.2f%n", grandTotalJagged);
    }
}

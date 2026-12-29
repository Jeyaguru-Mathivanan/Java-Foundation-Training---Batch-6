package billing;

import java.util.Scanner;

public class UtilityBillingCalculator {

    static double calculateEnergyCharge(int units) {

        double charge;

        if (units <= 100) {
            charge = units * 2;
        }
        else if (units <= 200) {
            charge = (100 * 2) + (units - 100) * 3;
        }
        else if (units <= 400) {
            charge = (100 * 2) + (100 * 3) + (units - 200) * 5;
        }
        else {
            charge = (100 * 2) + (100 * 3) + (200 * 5) + (units - 400) * 7;
        }

        return charge;
    }

    static double getFixedCharge(String category) {

        return switch (category.toLowerCase()) {
            case "domestic" -> 50;
            case "commercial" -> 100;
            case "industrial" -> 200;
            default -> 0;
        };
    }

    static double calculateBill(int units, String category, boolean latePayment, boolean onlinePayment) {

        double energyCharge = calculateEnergyCharge(units);
        double fixedCharge = getFixedCharge(category);
        double surcharge = latePayment ? energyCharge * 0.05 : 0;
        double rebate = onlinePayment ? energyCharge * 0.02 : 0;
        double finalBill = (energyCharge + fixedCharge) + surcharge - rebate;

        return finalBill;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("UTILITY BILLING CALCULATOR");

        System.out.print("Enter category (Domestic/Commercial/Industrial): ");
        String category = sc.next();

        double fixedCharge = getFixedCharge(category);

        if (fixedCharge == 0) {
            System.out.println("Invalid consumer category.");
            sc.close();
            return;
        }

        int[] monthlyUnits = {100, 101, 200, 201, 250, 300, 400, 401, 150, 175, 220, 350};

        System.out.println("\n12 MONTH ELECTRICITY STATEMENT");

        System.out.printf("%-10s %-12s %-15s %-12s%n", "Month", "Units", "Energy Charge", "Total Bill");


        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August",
            "September", "October", "November", "December"};

        for (int i = 0; i < 12; i++) {

            double energy = calculateEnergyCharge(monthlyUnits[i]);

            double total = calculateBill(monthlyUnits[i], category, false, false);

            System.out.printf("%-10s %-12d %-15.2f %-12.2f%n", months[i], monthlyUnits[i], energy, total);
        }

        int units;

        do {
            System.out.print("\nEnter meter reading in units (0 to stop): ");
            units = sc.nextInt();

            if (units < 0) {
                System.out.println("Invalid reading. Enter a positive value.");
            }
            else if (units > 0) {

                System.out.print("Is payment late? (True/False): ");
                boolean late = sc.nextBoolean();

                System.out.print("Is payment online? (True/False): ");
                boolean online = sc.nextBoolean();

                double energy = calculateEnergyCharge(units);

                double total = calculateBill(units, category, late, online);

                System.out.println("\nEnergy Charge : Rs." + energy);
                System.out.println("Fixed Charge  : Rs." + fixedCharge);
                System.out.printf("Final Bill    : Rs.%.2f%n", total);
            }

        } while (units != 0);

        System.out.println("\nPRIMITIVE CASTING EXAMPLES");

        int a = 5;
        int b = 2;

        System.out.println("Integer division: " + (a / b));

        double correctDivision = (double) a / b;

        System.out.println("Correct division: " + correctDivision);

        int overflow = Integer.MAX_VALUE + 1;

        System.out.println("Integer overflow: " + overflow);

        long safeValue = (long) Integer.MAX_VALUE + 1;

        System.out.println("Using long: " + safeValue);

        double amount = 99.99;

        int truncated = (int) amount;
        int rounded = (int) Math.round(amount);

        System.out.println("Double to int (truncated): " + truncated);
        System.out.println("Double to int (rounded): " + rounded);

        sc.close();
    }
}

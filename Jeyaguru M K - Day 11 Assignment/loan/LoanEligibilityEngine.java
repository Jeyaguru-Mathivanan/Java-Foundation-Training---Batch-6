package loan;

import java.util.Scanner;

class LoanEligibilityEngine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int approvals = 0;
        int approvalLimit = 3;

        System.out.println("LOAN ELIGIBILITY ENGINE");

        for (int i = 1; i <= 10; i++) {

            System.out.println("\nApplicant Details:" + i);

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter monthly income: ");
            double income = sc.nextDouble();

            System.out.print("Enter monthly EMI: ");
            double emi = sc.nextDouble();

            System.out.print("Enter credit score: ");
            int creditScore = sc.nextInt();

            System.out.print("Enter employment type (Salaried/Self-employed): ");
            String employment = sc.next();

            System.out.print("Enter existing loans: ");
            int existingLoans = sc.nextInt();

            if (age < 0 || income <= 0 || emi < 0 || creditScore < 300 || creditScore > 850 || existingLoans < 0) {
                System.out.println("Invalid applicant record. Skipping.");
                continue;
            }

            String decision = "Approved";
            String reason = "All criteria satisfied";

            if (age < 21 || age > 60) {
                decision = "Rejected";
                reason = "Age criteria failed";
            }
            else if (emi / income > 0.40) {
                decision = "Rejected";
                reason = "EMI ratio exceeds 40%";
            }
            else if (creditScore < 650) {
                decision = "Rejected";
                reason = "Low credit score";
            }
            else if (!employment.equalsIgnoreCase("Salaried") && !employment.equalsIgnoreCase("Self-employed")) {
                decision = "Rejected";
                reason = "Employment criteria failed";
            }
            else {
                if (existingLoans > 2) {
                    decision = "Rejected";
                    reason = "Existing loan limit exceeded";
                }
            }

            String loanProduct = "Not Eligible";
            double interestRate = 0.0;

            if (decision.equals("Approved")) {

                Object score = Integer.valueOf(creditScore);

                switch (score) {

                    case Integer s when s >= 750 && s <= 850 -> {
                        loanProduct = "Premium";
                        interestRate = 8.5;
                    }

                    case Integer s when s >= 700 && s < 750 -> {
                        loanProduct = "Standard";
                        interestRate = 10.0;
                    }

                    case Integer s when s >= 650 && s < 700 -> {
                        loanProduct = "Basic";
                        interestRate = 12.0;
                    }

                    default -> {
                        loanProduct = "Not Eligible";
                        interestRate = 0.0;
                    }
                }

                approvals++;
            }

            System.out.println("\n----- Applicant Result -----");

            System.out.printf("%-15s : %s%n", "Name", name);
            System.out.printf("%-15s : %s%n", "Decision", decision);
            System.out.printf("%-15s : %s%n", "Reason", reason);
            System.out.printf("%-15s : %s%n", "Loan Product", loanProduct);
            System.out.printf("%-15s : %.2f%%%n", "Interest Rate", interestRate);

            if (approvals >= approvalLimit) {
                System.out.println("\nDaily approval limit reached.");
                break;
            }
        }

        System.out.println("\nTotal approvals: " + approvals);

        sc.close();
    }
}

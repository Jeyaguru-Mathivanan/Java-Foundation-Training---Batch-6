package Set1;

import java.io.*;
import java.util.*;
import java.util.stream.*;

class PaymentException extends Exception {
    PaymentException(String message) {
        super(message);
    }
}

class ValidationException extends PaymentException {
    ValidationException(String message) {
        super(message);
    }

    ValidationException(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }
}

class InvalidAmountException extends ValidationException {
    InvalidAmountException(String message) {
        super(message);
    }

    InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ReconciliationException extends PaymentException {
    ReconciliationException(String message) {
        super(message);
    }
}

class Payment {
    String mode;
    double amount;

    Payment(String mode, double amount) {
        this.mode = mode;
        this.amount = amount;
    }
}

class AuditWriter implements AutoCloseable {
    PrintWriter writer;

    AuditWriter(String file) throws IOException {
        writer = new PrintWriter(new FileWriter(file));
    }

    void write(String message) {
        writer.println(message);
    }

    public void close() {
        writer.close();
        System.out.println("Audit writer closed");
    }
}

public class PaymentFileIngestion {

    static double validateAmount(String value) throws InvalidAmountException {
        try {
            double amount = Double.parseDouble(value);
            if (amount <= 0) {
                throw new InvalidAmountException("Amount must be positive");
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new InvalidAmountException(
                    "Invalid amount format", e);
        }
    }

    static void createFile() throws IOException {
        try (PrintWriter writer = new PrintWriter("payments.csv")) {
            writer.println("ID,Mode,Amount");
            String[] modes = {"UPI", "CARD", "CASH"};
            for (int i = 1; i <= 200; i++) {
                String amount = String.valueOf(i * 100);
                if (i % 20 == 0) amount = "ABC";
                else if (i % 15 == 0) amount = "-500";
                writer.println(i + "," + modes[i % 3] + "," + amount);
            }
        }
    }

    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        try {
            createFile();
            try (AuditWriter audit = new AuditWriter("audit.txt")) {
                try (BufferedReader reader = new BufferedReader(new FileReader("payments.csv"))) {
                    reader.readLine();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] data = line.split(",");
                        try {
                            double amount = validateAmount(data[2]);
                            payments.add(new Payment(data[1], amount));
                            audit.write("Processed: " + data[0]);
                        } catch (InvalidAmountException e) {
                            errors.add(e.getMessage());
                            audit.write("Failed: " + data[0]);
                        } catch (ValidationException e) {
                            errors.add(e.getMessage());
                        } catch (PaymentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
                System.out.println("BufferedReader closed");
            }

            if (payments.isEmpty()) {
                throw new ReconciliationException("No valid payments found");
            }

            Map<String, Long> errorCount = errors.stream().collect(Collectors.groupingBy(
                                    error -> error, Collectors.counting()));

            Map<String, Double> totalAmount = payments.stream().collect(Collectors.groupingBy(
                    payment -> payment.mode, Collectors.summingDouble(payment -> payment.amount)));

            try (PrintWriter report = new PrintWriter("error_summary.txt")) {
                report.println("Error Summary");
                errorCount.forEach((error, count) ->report.println(error + " : " + count));
                report.println("\nPayment Mode Totals");
                totalAmount.forEach((mode, total) -> report.println(mode + " : " + total));
            }

            System.out.println("\nError Summary:");
            errorCount.forEach((error, count) -> System.out.println(error + " : " + count));

            System.out.println("\nPayment Totals:");
            totalAmount.forEach((mode, total) -> System.out.println(mode + " : " + total));
        } catch (ReconciliationException e) {
            System.out.println(e.getMessage());
        } catch (PaymentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
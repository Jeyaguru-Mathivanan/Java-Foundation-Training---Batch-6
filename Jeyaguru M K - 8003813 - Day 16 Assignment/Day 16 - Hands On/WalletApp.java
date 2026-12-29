public class WalletApp {
    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static int balance = 500;

    static void withdraw(int amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (amount > balance) throw new InsufficientFundsException("Need " + amount + " but balance is " + balance);
        balance -= amount;
    }

    public static void main(String[] args) {
        String[] requests = {"200", "abc", "900", "100"};

        for (String request : requests) {
            try {
                int amount = Integer.parseInt(request);
                withdraw(amount);
                System.out.println("Withdrew " + amount);
            } catch (NumberFormatException e) {
                System.out.println("Not a number: " + request);
            } catch (InsufficientFundsException e) {
                System.out.println("Refused: " + e.getMessage());
            } finally {
                System.out.println("Balance now " + balance);
            }
        }

        try {
            withdraw(-5);
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

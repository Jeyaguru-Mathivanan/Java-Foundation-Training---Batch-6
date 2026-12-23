import java.util.Objects;

interface Deduplicatable {

}

@FunctionalInterface
interface CustomerValidator {
    boolean isValid(Customer customer);
}

interface Notifier {
    void send(String recipient, String message);

    default void sendWelcome(String recipient, String customerName) {
        send(recipient, "Welcome to CRM, " + customerName + "!");
    }

    static boolean isValidDestination(String destination) {
        return destination != null && !destination.trim().isEmpty();
    }
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        if (Notifier.isValidDestination(recipient) && recipient.contains("@")) {
            System.out.println("[EMAIL -> " + recipient + "] " + message);
        } else {
            System.out.println("[EMAIL FAILED] Invalid email: " + recipient);
        }
    }
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        if (Notifier.isValidDestination(recipient)) {
            System.out.println("[SMS   -> " + recipient + "] " + message);
        } else {
            System.out.println("[SMS FAILED] Invalid phone: " + recipient);
        }
    }
}

class StringCleaner {
    public static String cleanAndNormalizeEmail(String email) {
        return (email == null) ? "" : email.trim().toLowerCase();
    }

    public static String cleanName(String fullName) {
        return (fullName == null) ? "" : fullName.trim().replaceAll("\\s+", " ");
    }

    public static String[] splitFullName(String fullName) {
        String cleaned = cleanName(fullName);
        int lastSpace = cleaned.lastIndexOf(' ');
        if (lastSpace == -1) {
            return new String[]{cleaned, ""};
        }
        return new String[]{
            cleaned.substring(0, lastSpace),
            cleaned.substring(lastSpace + 1)
        };
    }

    public static String maskPhone(String phone) {
        if (phone == null) return "****";
        String digits = phone.trim().replaceAll("[^0-9]", "");
        if (digits.length() <= 4) return "****";
        return "*".repeat(digits.length() - 4) + digits.substring(digits.length() - 4);
    }
}

public class Customer implements Deduplicatable {
    private final String id;
    private final String fullName;
    private final String email;
    private final String phone;

    public Customer(String id, String fullName, String email, String phone) {
        this.id = id;
        this.fullName = StringCleaner.cleanName(fullName);
        this.email = StringCleaner.cleanAndNormalizeEmail(email);
        this.phone = (phone == null) ? "" : phone.trim();
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(email, customer.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return String.format("Customer{id='%s', name='%s', email='%s', phone='%s'}",
                id, fullName, email, StringCleaner.maskPhone(phone));
    }
}

record CustomerRecord(String id, String fullName, String email, String phone) implements Deduplicatable {

    public CustomerRecord {
        fullName = StringCleaner.cleanName(fullName);
        email = StringCleaner.cleanAndNormalizeEmail(email);
        phone = (phone == null) ? "" : phone.trim();
    }
}

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CustomerDeduplication {
    public static void main(String[] args) {
        System.out.println("CUSTOMER DE-DUPLICATION");
        List<Customer> incomingRecords = List.of(
            new Customer("WEB-101", "  Arjun   Kumar ", "Arjun.Kumar@Example.COM ", "9876543210"),
            new Customer("APP-202", "Arjun K.", "  arjun.kumar@example.com", "9876543210"), // Duplicate email!
            new Customer("POS-303", "Meera Nair", "meera.nair@example.com", "9123456789"),
            new Customer("WEB-104", "MEERA NAIR", "MEERA.NAIR@EXAMPLE.COM  ", "9999988888")  // Duplicate email!
        );

        System.out.println("Incoming records count : " + incomingRecords.size());
        Set<Customer> uniqueCustomers = new HashSet<>(incomingRecords);
        System.out.println("Unique records count   : " + uniqueCustomers.size());
        uniqueCustomers.forEach(System.out::println);

        System.out.println("RECORD COMPARISON");
        CustomerRecord rec1 = new CustomerRecord("WEB-101", "Arjun Kumar", "arjun@example.com", "9876543210");
        CustomerRecord rec2 = new CustomerRecord("APP-202", "Arjun Kumar", "ARJUN@example.com", "9876543210");

        System.out.println("Record toString() : " + rec1);
        System.out.println("rec1.equals(rec2) : " + rec1.equals(rec2)
                + " (false because Record compares ALL components, including 'id')");

        System.out.println("STRING API, IMMUTABILITY & CONSTANT POOL");
        String rawName = "   Priya   Darshini   ";
        String[] parts = StringCleaner.splitFullName(rawName);
        System.out.println("First Name : '" + parts[0] + "' | Last Name: '" + parts[1] + "'");
        System.out.println("Masked Phone  : " + StringCleaner.maskPhone("9876543210"));

        String original = "CRM_DATA";
        original.toLowerCase();
        System.out.println("Immutability check (after ignored toLowerCase): " + original);

        String pool1 = "customer@crm.com";                     
        String pool2 = "customer@crm.com";                     
        String heapStr = new String("customer@crm.com");       
        String internedStr = heapStr.intern();                 

        System.out.println("pool1 == pool2          : " + (pool1 == pool2));          
        System.out.println("pool1 == heapStr        : " + (pool1 == heapStr));        
        System.out.println("pool1.equals(heapStr)   : " + pool1.equals(heapStr));     
        System.out.println("pool1 == heapStr.intern : " + (pool1 == internedStr));   

        System.out.println("NOTIFIER INTERFACE");
        Notifier emailNotifier = new EmailNotifier();
        Notifier smsNotifier = new SmsNotifier();

        for (Customer c : uniqueCustomers) {
            emailNotifier.sendWelcome(c.getEmail(), c.getFullName());
            smsNotifier.sendWelcome(c.getPhone(), c.getFullName());
        }

        System.out.println("MARKER & FUNCTIONAL INTERFACES");
        CustomerValidator validEmailRule = c -> c.getEmail().contains("@") && c.getPhone().length() == 10;

        for (Customer c : uniqueCustomers) {
            if (c instanceof Deduplicatable && validEmailRule.isValid(c)) {
                System.out.println("Verified & Marked for De-dup: " + c.getEmail());
            }
        }
    }
}

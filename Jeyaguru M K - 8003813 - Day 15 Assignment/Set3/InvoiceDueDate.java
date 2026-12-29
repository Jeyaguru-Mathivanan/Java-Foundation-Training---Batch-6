package Set3;

import java.util.*;
import java.util.function.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.ChronoUnit;

public class InvoiceDueDate {
    static class Invoice {
        int id;
        LocalDate invoiceDate;
        LocalDate dueDate;
        Invoice(int id, LocalDate invoiceDate) {
            this.id = id;
            this.invoiceDate = invoiceDate;
            this.dueDate = invoiceDate.plusDays(30);
        }
        @Override
        public String toString() {
            return "Invoice: " + id
                    + ", Invoice date: " + invoiceDate
                    + ", Due date: " + dueDate;
        }
    }

    static long overdueDays(Invoice invoice, LocalDate today) {
        long days = ChronoUnit.DAYS.between(invoice.dueDate, today);
        return Math.max(days, 0);
    }

    static LocalDate nextWorkingDay(LocalDate date, List<LocalDate> holidays) {
        date = date.plusDays(1);
        while (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY
                || holidays.contains(date)) {
            date = date.plusDays(1);
        }
        return date;
    }
    public static void main(String[] args) {
        LocalDate invoiceDate = LocalDate.of(2026, 11, 15);
        LocalDate today = LocalDate.of(2026, 12, 28);
        Invoice invoice = new Invoice(101, invoiceDate);

        Period period = Period.between(invoice.dueDate, today);
        System.out.println("Invoice date: " + invoice.invoiceDate);
        System.out.println("Due date: " + invoice.dueDate);
        System.out.println("Overdue days: " + overdueDays(invoice, today));
        System.out.println("Period: " + period.getMonths() + " months and " + period.getDays() + " days");

        ZonedDateTime utcTime = ZonedDateTime.of(2026, 12, 28, 10,
                30, 0, 0, ZoneId.of("UTC"));
        ZonedDateTime indiaTime = utcTime.withZoneSameInstant(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime newYorkTime = utcTime.withZoneSameInstant(ZoneId.of("America/New_York"));

        System.out.println("\nTime zone conversion:");
        System.out.println("UTC: " + utcTime);
        System.out.println("India: " + indiaTime);
        System.out.println("New York: " + newYorkTime);

        Instant instant = utcTime.toInstant();
        LocalDateTime localDateTime = utcTime.toLocalDateTime();
        System.out.println("\nInstant: " + instant);
        System.out.println("LocalDateTime: " + localDateTime);

        List<LocalDate> holidays = new ArrayList<>();
        holidays.add(LocalDate.of(2026, 12, 28));
        LocalDate friday = LocalDate.of(2026, 12, 25);
        System.out.println("\nGiven date: " + friday);
        System.out.println("Next working day: " + nextWorkingDay(friday, holidays));

        DateTimeFormatter format1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter format2 = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        System.out.println("\nDate formatting:");
        System.out.println(today.format(format1));
        System.out.println(today.format(format2));

        try {
            LocalDate parsedDate = LocalDate.parse("25-12-2026", format1);
            System.out.println("Parsed date: " + parsedDate);
            LocalDate invalidDate = LocalDate.parse("40-12-2026", format1);
            System.out.println(invalidDate);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format or value");
        }

        Supplier<LocalDate> currentDate = LocalDate::now;
        Consumer<Invoice> printInvoice = System.out::println;
        BiPredicate<Invoice, LocalDate> isOverdue = (i, date) -> date.isAfter(i.dueDate);
        System.out.println("\nFunctional interfaces:");
        System.out.println("Current system date: " + currentDate.get());
        printInvoice.accept(invoice);
        System.out.println("Is overdue: " + isOverdue.test(invoice, today));

        List<Invoice> invoices = new ArrayList<>();
        invoices.add(new Invoice(101, LocalDate.of(2026, 11, 1)));
        invoices.add(new Invoice(102, LocalDate.of(2026, 10, 10)));
        invoices.add(new Invoice(103, LocalDate.of(2026, 11, 15)));
        invoices.add(new Invoice(104, LocalDate.of(2026, 12, 1)));
        invoices.add(new Invoice(105, LocalDate.of(2026, 10, 25)));

        System.out.println("\nOverdue invoices:");
        invoices.stream().filter(i -> isOverdue.test(i, today))
                .sorted((a, b) -> Long.compare(overdueDays(b, today),overdueDays(a, today)))
                .forEach(i -> System.out.println(
                        "Invoice: " + i.id + ", Overdue days: " + overdueDays(i, today)));
    }
}
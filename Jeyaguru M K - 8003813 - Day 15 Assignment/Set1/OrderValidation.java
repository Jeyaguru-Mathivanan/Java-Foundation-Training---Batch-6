package Set1;

import java.util.*;
import java.util.function.*;
import java.time.LocalDate;

public class OrderValidation {

    static class Order {
        int id;
        double amount;
        String pincode;
        boolean stockAvailable;
        LocalDate couponExpiry;
        String paymentMode;

        Order(int id, double amount, String pincode, boolean stockAvailable,
              LocalDate couponExpiry, String paymentMode) {
            this.id = id;
            this.amount = amount;
            this.pincode = pincode;
            this.stockAvailable = stockAvailable;
            this.couponExpiry = couponExpiry;
            this.paymentMode = paymentMode;
        }

        @Override
        public String toString() {
            return "Order ID: " + id + ", Amount: " + amount;
        }
    }

    static Optional<Order> findOrderById(List<Order> orders, int id) {
        return orders.stream().filter(o -> o.id == id).findFirst();
    }

    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 12, 28);

        Predicate<Order> validAmount = o -> o.amount > 0;
        Predicate<Order> validPincode = o -> o.pincode.matches("\\d{6}");
        Predicate<Order> stockAvailable = o -> o.stockAvailable;
        Predicate<Order> validCoupon = o -> !o.couponExpiry.isBefore(today);

        Predicate<Order> validPayment =
                o -> o.paymentMode.equalsIgnoreCase("UPI")
                        || o.paymentMode.equalsIgnoreCase("Card")
                        || o.paymentMode.equalsIgnoreCase("Cash");
        Predicate<Order> validOrder = validAmount.and(validPincode).and(stockAvailable)
                .and(validCoupon).and(validPayment);
        Predicate<Order> invalidOrder = validOrder.negate();
        Predicate<Order> digitalPayment = o -> o.paymentMode.equalsIgnoreCase("UPI");
        Predicate<Order> cardPayment = o -> o.paymentMode.equalsIgnoreCase("Card");
        Predicate<Order> onlinePayment = digitalPayment.or(cardPayment);

        List<Order> orders = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            orders.add(new Order(i, i * 500, "600001",
                    true, today.plusDays(10), "UPI"
            ));
        }

        orders.get(1).amount = 0;
        orders.get(3).pincode = "123";
        orders.get(5).stockAvailable = false;
        orders.get(7).couponExpiry = today.minusDays(1);
        orders.get(9).paymentMode = "Cheque";

        System.out.println("Valid orders:");
        orders.stream().filter(validOrder).forEach(System.out::println);

        System.out.println("\nInvalid orders:");
        orders.stream().filter(invalidOrder).forEach(System.out::println);

        System.out.println("\nOnline payment orders:");
        orders.stream().filter(onlinePayment).forEach(System.out::println);

        UnaryOperator<Double> discount = amount -> amount - (amount * 0.10);

        BiFunction<Double, Double, Double> tax = (amount, rate) -> amount * rate / 100;

        Function<Order, Double> payableAmount = o -> {
                    double discounted = discount.apply(o.amount);
                    return discounted + tax.apply(discounted, 18.0);
                };

        Order firstOrder = orders.get(0);

        System.out.println("\nOriginal amount: " + firstOrder.amount);
        System.out.println("After discount: " + discount.apply(firstOrder.amount));
        System.out.println("Tax: " + tax.apply(discount.apply(firstOrder.amount), 18.0));
        System.out.println("Payable amount: " + payableAmount.apply(firstOrder));

        System.out.println("\nOptional demonstration:");
        String result = findOrderById(orders, 1)
                .map(o -> "Found order: " + o.id).orElse("Order not found");
        System.out.println(result);

        String missing = findOrderById(orders, 100)
                .map(o -> "Found order: " + o.id).orElse("Order not found");
        System.out.println(missing);

        try {
            Order order = findOrderById(orders, 100)
                    .orElseThrow(() -> new RuntimeException("Order not found"));
            System.out.println(order);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        int minimumAmount = 1000;
        Predicate<Order> oldRule = new Predicate<Order>() {
            @Override
            public boolean test(Order o) {
                return o.amount >= minimumAmount;
            }
        };
        Predicate<Order> newRule = o -> o.amount >= minimumAmount;

        System.out.println("\nAnonymous class result: " + oldRule.test(firstOrder));
        System.out.println("Lambda result: " + newRule.test(firstOrder));
    }
}
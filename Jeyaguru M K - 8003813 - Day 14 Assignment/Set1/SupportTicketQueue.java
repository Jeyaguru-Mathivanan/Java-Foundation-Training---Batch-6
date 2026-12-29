package Set1;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Iterator;

class Ticket {

    int ticketNumber;
    String user;
    String summary;
    String category;
    int priority;
    String creationTime;
    String status;

    Ticket(int ticketNumber, String user, String summary,
           String category, int priority,
           String creationTime, String status) {

        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.creationTime = creationTime;
        this.status = status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {return true;}
        if (!(obj instanceof Ticket other)) {return false;}
        return user.equals(other.user) && summary.equals(other.summary);
    }

    @Override
    public int hashCode() {return 31 * user.hashCode() + summary.hashCode();}

    @Override
    public String toString() {
        return ticketNumber + " | " + user + " | " + summary + " | " + category + " | "
                + priority + " | " + creationTime + " | " + status;
    }
}

class TicketComparator implements Comparator<Ticket> {

    @Override
    public int compare(Ticket t1, Ticket t2) {

        int result = Integer.compare(t2.priority, t1.priority);
        if (result == 0) {
            result = t1.creationTime.compareTo(t2.creationTime);
        }
        if (result == 0) {
            result = Integer.compare(t1.ticketNumber, t2.ticketNumber);
        }
        return result;
    }
}

public class SupportTicketQueue {

    public static void main(String[] args) {

        ArrayList<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101, "Arun", "VPN Issue",
                "Network", 3, "09:00", "Open"));

        tickets.add(new Ticket(102, "Bala", "Laptop Issue",
                "Hardware", 2, "09:05", "Open"));

        tickets.add(new Ticket(103, "Arun", "VPN Issue",
                "Network", 3, "09:10", "Open"));

        tickets.add(new Ticket(104, "Kiran", "Email Issue",
                "Software", 1, "09:15", "Resolved"));

        tickets.add(new Ticket(105, "Vijay", "Mouse Issue",
                "Hardware", 2, "09:20", "Open"));

        tickets.add(new Ticket(106, "Bala", "Email Issue",
                "Software", 3, "09:25", "Open"));

        tickets.add(new Ticket(107, "Priya", "VPN Issue",
                "Network", 3, "09:30", "Resolved"));

        tickets.add(new Ticket(108, "Ravi", "Keyboard Issue",
                "Hardware", 2, "09:35", "Open"));

        tickets.add(new Ticket(109, "Arun", "Printer Issue",
                "Hardware", 1, "09:40", "Open"));

        tickets.add(new Ticket(110, "Kiran", "VPN Issue",
                "Network", 3, "09:45", "Open"));

        tickets.add(new Ticket(111, "Vijay", "Mouse Issue",
                "Hardware", 2, "09:50", "Open"));

        tickets.add(new Ticket(112, "Priya", "Email Issue",
                "Software", 1, "09:55", "Resolved"));

        tickets.add(new Ticket(113, "Ravi", "Laptop Issue",
                "Hardware", 3, "10:00", "Open"));

        tickets.add(new Ticket(114, "Arun", "Password Issue",
                "Software", 2, "10:05", "Open"));

        tickets.add(new Ticket(115, "Bala", "VPN Issue",
                "Network", 3, "10:10", "Open"));

        tickets.add(new Ticket(116, "Kiran", "Mouse Issue",
                "Hardware", 1, "10:15", "Resolved"));

        tickets.add(new Ticket(117, "Vijay", "Email Issue",
                "Software", 2, "10:20", "Open"));

        tickets.add(new Ticket(118, "Priya", "Laptop Issue",
                "Hardware", 3, "10:25", "Open"));

        tickets.add(new Ticket(119, "Ravi", "VPN Issue",
                "Network", 2, "10:30", "Open"));

        tickets.add(new Ticket(120, "Arun", "Keyboard Issue",
                "Hardware", 1, "10:35", "Open"));

        tickets.add(new Ticket(121, "Bala", "Laptop Issue",
                "Hardware", 2, "10:40", "Open"));

        tickets.add(new Ticket(122, "Kiran", "Email Issue",
                "Software", 1, "10:45", "Open"));

        tickets.add(new Ticket(123, "Vijay", "VPN Issue",
                "Network", 3, "10:50", "Open"));

        tickets.add(new Ticket(124, "Priya", "Mouse Issue",
                "Hardware", 2, "10:55", "Resolved"));

        tickets.add(new Ticket(125, "Ravi", "Email Issue",
                "Software", 1, "11:00", "Open"));

        tickets.add(new Ticket(126, "Arun", "VPN Issue",
                "Network", 3, "11:05", "Open"));

        tickets.add(new Ticket(127, "Bala", "Keyboard Issue",
                "Hardware", 2, "11:10", "Open"));

        tickets.add(new Ticket(128, "Kiran", "Printer Issue",
                "Hardware", 3, "11:15", "Open"));

        tickets.add(new Ticket(129, "Vijay", "Laptop Issue",
                "Hardware", 2, "11:20", "Resolved"));

        tickets.add(new Ticket(130, "Priya", "Password Issue",
                "Software", 1, "11:25", "Open"));

        System.out.println("Total tickets received: " + tickets.size());

        LinkedHashSet<Ticket> uniqueTickets = new LinkedHashSet<>(tickets);

        System.out.println("Tickets after duplicate removal: " + uniqueTickets.size());

        System.out.println("Duplicate tickets removed: " + (tickets.size() - uniqueTickets.size()));

        ArrayList<Ticket> finalTickets = new ArrayList<>(uniqueTickets);

        System.out.println("\nUNIQUE TICKETS");

        for (Ticket ticket : finalTickets) {
            System.out.println(ticket);
        }

        TicketComparator comparator = new TicketComparator();
        finalTickets.sort(comparator);

        System.out.println("\nSORTED TICKETS");
        for (Ticket ticket : finalTickets) {
            System.out.println(ticket);
        }

        PriorityQueue<Ticket> workQueue = new PriorityQueue<>(comparator);

        for (Ticket ticket : finalTickets) {
            workQueue.offer(ticket);
        }

        System.out.println("\nTICKET PROCESSING ORDER");
        while (!workQueue.isEmpty()) {
            Ticket ticket = workQueue.poll();
            System.out.println("Processing Ticket: " + ticket.ticketNumber
                    + " | Priority: " + ticket.priority + " | Time: " + ticket.creationTime);
        }

        HashMap<String, Integer> categoryCount = new HashMap<>();

        TreeMap<String, Integer> userCount = new TreeMap<>();

        for (Ticket ticket : finalTickets) {
            if (categoryCount.containsKey(ticket.category)) {
                categoryCount.put(ticket.category, categoryCount.get(ticket.category) + 1);
            } else {
                categoryCount.put(ticket.category, 1);
            }

            if (userCount.containsKey(ticket.user)) {
                userCount.put(ticket.user, userCount.get(ticket.user) + 1);
            } else {
                userCount.put(ticket.user, 1);
            }
        }

        System.out.println("\nCATEGORY-WISE REPORT");
        for (String category : categoryCount.keySet()) {
            System.out.println(category + " : " + categoryCount.get(category));
        }

        System.out.println("\nUSER-WISE REPORT");
        for (String user : userCount.keySet()) {
            System.out.println(user + " : " + userCount.get(user));
        }

        Iterator<Ticket> iterator = finalTickets.iterator();

        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.status.equalsIgnoreCase("Resolved")) {
                System.out.println("Removing resolved ticket: " + ticket.ticketNumber);
                iterator.remove();
            }
        }

        System.out.println("\nREMAINING OPEN TICKETS");
        for (Ticket ticket : finalTickets) {
            System.out.println(ticket);
        }

        System.out.println("Total remaining tickets: " + finalTickets.size());
    }
}

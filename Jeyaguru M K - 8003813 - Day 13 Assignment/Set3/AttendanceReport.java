import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AttendanceReport {

    public static void main(String[] args) {

        String[] rawLogs = {
            "  L101|Asha|2024-03-01|P  ",
            "L101|Asha|2024-03-02|P",
            "L101|Asha|2024-03-03|A",
            "L102|Karthik|2024-03-01|P",
            "L102|Karthik|2024-03-02|P",
            "L102|Karthik|2024-03-03|P",
            "L103|Divya|2024-03-01|A",
            "L103|Divya|2024-03-02|X",
            "L104|Rohan|2024-03-01",
            "   "
        };

        List<AttendanceRecord> validRecords = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        for (int i = 0; i < rawLogs.length; i++) {
            String line = rawLogs[i].strip();
            if (line.isEmpty()) {
                errors.add("Line " + (i + 1) + ": Empty record");
                continue;
            }

            String[] parts = line.split("\\|");
            if (parts.length != 4) {
                errors.add("Line " + (i + 1) + ": Expected 4 fields -> " + line);
                continue;
            }

            String id = parts[0].strip();
            String name = parts[1].strip();
            String date = parts[2].strip();
            String statusStr = parts[3].strip().toUpperCase();

            if (id.isEmpty() || name.isEmpty() || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                errors.add("Line " + (i + 1) + ": Invalid ID, name, or date format -> " + line);
                continue;
            }

            if (!statusStr.equals("P") && !statusStr.equals("A")) {
                errors.add("Line " + (i + 1) + ": Status must be P or A -> " + line);
                continue;
            }

            validRecords.add(new AttendanceRecord(id, name, date, statusStr.charAt(0)));
        }

        Course javaCourse = new Course("JFS-101", "Java Full Stack");
        Map<Course, Map<Learner, int[]>> attendanceMap = new LinkedHashMap<>();
        attendanceMap.put(javaCourse, new LinkedHashMap<>());

        for (AttendanceRecord rec : validRecords) {
            Learner learnerKey = new Learner(rec.learnerId(), rec.learnerName());
            Map<Learner, int[]> courseRecords = attendanceMap.get(javaCourse);

            courseRecords.putIfAbsent(learnerKey, new int[]{0, 0});
            int[] stats = courseRecords.get(learnerKey);
            if (rec.status() == 'P') {
                stats[0]++;
            }
            stats[1]++;
        }

        printReport(javaCourse, attendanceMap.get(javaCourse), errors);

        if (!validRecords.isEmpty()) {
            AttendanceRecord sample = validRecords.get(0);
            System.out.println("\nSample Record (Immutable): " + sample);
        }

        runThreadSafetyDemo();
    }

    private static void printReport(Course course, Map<Learner, int[]> records, List<String> errors) {

        System.out.println(String.join(" | ", "BATCH ATTENDANCE REPORT", course.getCourseCode(), course.getTitle()));
        System.out.println(String.format("%-8s %-15s %-10s %-10s %s", "ID", "LEARNER", "PRESENT", "TOTAL", "PERCENTAGE"));

        for (Map.Entry<Learner, int[]> entry : records.entrySet()) {
            Learner l = entry.getKey();
            int present = entry.getValue()[0];
            int total = entry.getValue()[1];
            double pct = (total == 0) ? 0.0 : (present * 100.0) / total;

            String displayName = l.getName().length() > 14 ? l.getName().substring(0, 14) : l.getName();

            System.out.println(String.format("%-8s %-15s %-10d %-10d %.1f%%",
                    l.getLearnerId(), displayName, present, total, pct));
        }

        if (!errors.isEmpty()) {
            System.out.println("Lines Skipped:");
            for (String err : errors) {
                System.out.println("  - " + err);
            }
        }
    }

    private static void runThreadSafetyDemo() {
        StringBuilder sb = new StringBuilder();
        StringBuffer sbuf = new StringBuffer();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                sb.append("A");
                sbuf.append("A");
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nThread Safety Check (Expected length: 2000):");
        System.out.println("StringBuilder length : " + sb.length() + " (Not thread-safe)");
        System.out.println("StringBuffer length  : " + sbuf.length() + " (Thread-safe)");
    }
}

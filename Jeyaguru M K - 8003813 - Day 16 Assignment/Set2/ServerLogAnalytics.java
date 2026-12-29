package Set2;

import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.*;

record LogEntry(LocalDateTime time, String service, int responseTime, String status, String message) { }

public class ServerLogAnalytics {
    static void createLogFile(String file, int count) throws IOException {
        try (PrintWriter writer = new PrintWriter(file)) {
            String[] services = {"Payment", "Login", "Order"};
            String[] messages = {"Timeout", "Database Error", "Connection Failed", "Server Error"};
            for (int i = 1; i <= count; i++) {
                if (i % 25 == 0) {
                    writer.println("Invalid log");
                    continue;
                }
                String service = services[i % 3];
                String status = i % 2 == 0 ? "ERROR" : "SUCCESS";
                writer.println(LocalDateTime.now().minusMinutes(i) + "," + service + "," + (i * 10) + ","
                        + status + "," + messages[i % 4]);
            }
        }
    }

    static LogEntry parseLog(String line) {
        try {
            String[] data = line.split(",");
            return new LogEntry(LocalDateTime.parse(data[0]), data[1], Integer.parseInt(data[2]), data[3], data[4]);
        } catch (DateTimeParseException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }
    public static void main(String[] args) throws IOException {
        createLogFile("server.log", 100);
        createLogFile("large_server.log", 100000);

        List<LogEntry> logs;

        try (Stream<String> lines = Files.lines(Path.of("server.log"))) {
            logs = lines.map(ServerLogAnalytics::parseLog).filter(Objects::nonNull).toList();
        }

        System.out.println("Distinct Error Messages:");

        logs.stream().filter(log -> log.status().equals("ERROR")).map(LogEntry::message)
                .flatMap(message ->Arrays.stream(message.split(";"))).distinct()
                .sorted().limit(10).forEach(System.out::println);

        Map<Integer, Long> hourlyErrors = logs.stream().filter(log -> log.status().equals("ERROR"))
                .collect(Collectors.groupingBy(log -> log.time().getHour(), Collectors.counting()));

        System.out.println("\nErrors per hour:");
        System.out.println(hourlyErrors);

        Map<String, Double> averageResponse = logs.stream().collect(Collectors.groupingBy(
                LogEntry::service, Collectors.averagingDouble(LogEntry::responseTime)));

        System.out.println("\nAverage response time:");
        System.out.println(averageResponse);

        int maxReduce = logs.stream().map(LogEntry::responseTime).reduce(0, Integer::max);

        int maxMethod = logs.stream().mapToInt(LogEntry::responseTime).max().orElse(0);
        System.out.println("\nMaximum using reduce: " + maxReduce);
        System.out.println("Maximum using max: " + maxMethod);

        String services = logs.stream().map(LogEntry::service).distinct().collect(Collectors.joining(", "));
        System.out.println("\nServices: " + services);

        List<String> largeLogs = Files.readAllLines(Path.of("large_server.log"));
        long start = System.nanoTime();
        long streamCount = largeLogs.stream().filter(line -> line.contains("ERROR")).count();
        long streamTime = System.nanoTime() - start;
        start = System.nanoTime();
        long loopCount = 0;
        for (String line : largeLogs) {
            if (line.contains("ERROR")) {
                loopCount++;
            }
        }

        long loopTime = System.nanoTime() - start;
        start = System.nanoTime();

        long parallelCount = largeLogs.parallelStream().filter(line -> line.contains("ERROR")).count();
        long parallelTime = System.nanoTime() - start;

        System.out.println("\nStream count: " + streamCount);
        System.out.println("Stream time: " + streamTime + " ns");

        System.out.println("Loop count: " + loopCount);
        System.out.println("Loop time: " + loopTime + " ns");

        System.out.println("Parallel count: " + parallelCount);
        System.out.println("Parallel time: " + parallelTime + " ns");
    }
}

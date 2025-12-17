import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeExample {
    public static void main(String[] args) {
        // Create and display today's date
        LocalDate today = LocalDate.now();
        System.out.println("Today's Date: " + today);

        // Adding and subtracting dates
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate lastMonth = today.minusMonths(1);
        System.out.println("Next Week: " + nextWeek);
        System.out.println("Last Month: " + lastMonth);

        // Date comparison
        LocalDate futureDate = LocalDate.of(2023, 12, 1);
        System.out.println("Is future date after today? " + futureDate.isAfter(today));

        // Formatting dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = today.format(formatter);
        System.out.println("Formatted Date: " + formattedDate);

        // Parsing a date
        LocalDate parsedDate = LocalDate.parse("03-11-2023", formatter);
        System.out.println("Parsed Date: " + parsedDate);

        // Calculate duration
        LocalDateTime startTime = LocalDateTime.of(2023, 11, 1, 10, 0);
        LocalDateTime endTime = LocalDateTime.now();
        Duration duration = Duration.between(startTime, endTime);
        System.out.println("Duration in seconds: " + duration.getSeconds());
    }
}
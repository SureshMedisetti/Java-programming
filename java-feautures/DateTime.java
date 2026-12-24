import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTime {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalTime currentTime = LocalTime.now();
        System.out.println(currentTime);

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        Instant now = Instant.now();
        System.out.println(now);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        String formattedDate = today.format(format);
        System.out.println(formattedDate);
    }
}

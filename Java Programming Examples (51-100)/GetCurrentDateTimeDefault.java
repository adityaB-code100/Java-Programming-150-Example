// Get Current date and time in default format
import java.time.LocalDateTime;

public class GetCurrentDateTimeDefault {

    public static void main(String[] args) {
        LocalDateTime current = LocalDateTime.now();

        System.out.println("Current Date and Time is: " + current);
    }
}


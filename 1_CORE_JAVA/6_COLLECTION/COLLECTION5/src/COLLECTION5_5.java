import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class COLLECTION5_5 {

    public static void main(String[] args) {

        /// New data and time API --- JAVA8 from the time package
        /// here we can use only *now* and *of* method only ,*new* keyword can't be used

        LocalDate d = LocalDate.now();/// inside the now method the logic is present which internally creates the date object
        System.out.println(d);

        int DayOfMonth = d.getDayOfMonth();
        int DayOfYear = d.getDayOfYear();
        int month = d.getDayOfMonth();
        int year = d.getYear();

        System.out.println(DayOfMonth);
        System.out.println(DayOfYear);
        System.out.println(month);
        System.out.println(year);

        /// we can even take user input and store it by ourselves

        LocalDate dob = LocalDate.of(2005,11,8);
        System.out.println(dob);
        System.out.println("*********************");

        /// similarly we also have another class LocalTime

        LocalTime time = LocalTime.now();
        System.out.println(time);

        int hour = time.getHour();
        int minutes = time.getMinute();
        int seconds = time.getSecond();
        int nanoseconds = time.getNano();

        System.out.println(hour);
        System.out.println(minutes);
        System.out.println(seconds);
        System.out.println(nanoseconds);
        System.out.println("***********************");

        /// we can print the zone as well using that
        LocalTime zone = LocalTime.now();
        System.out.println(zone);

        /// similarly we have other class as well

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

    }
}

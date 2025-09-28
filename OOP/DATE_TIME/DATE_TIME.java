package OOP.DATE_TIME;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;


public class DATE_TIME {
    public static void main(String[] args) {
        
        // Date and Time --> LocalDate , LocalTime , LocalDateTime , UTC timestamp 
        LocalDate date = LocalDate.now();       // (LocalDate)
        LocalTime time = LocalTime.now();       // (LocalTime)
        LocalDateTime localDateTime = LocalDateTime.now(); //(LocalDateTime)

        Instant instant = Instant.now();

        System.out.println(date);                   // 2025-07-28 (LocalDate)
        System.out.println(time);                   // 13:49:13.524371200 (LocalTime)
        System.out.println(localDateTime);          // 2025-07-28 T 13:49:13.524371200 (LocalDateTime)
        System.out.println(instant);         

        // CUSTOM DATE TIME FORMAT 

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy  HH:mm:ss ");
        String newDateTime = localDateTime.format(timeFormatter);
        
        System.out.println("\nCUSTOM DATE TIME BELOW :\n");
        System.out.println(newDateTime);

        // CUSTOM DATE OBJECT

        LocalDate date1 = LocalDate.of(2033 ,3 ,4 );        // OWN YEAR DATE AND MONTH 
        System.out.println(date1);

        // CUSTOM DATE AND TIME OBJECT 

        LocalDateTime localDateTime1 = LocalDateTime.of(2033 ,3 ,4, 12, 0, 0);  
        System.out.println(localDateTime1);




    }
    
}

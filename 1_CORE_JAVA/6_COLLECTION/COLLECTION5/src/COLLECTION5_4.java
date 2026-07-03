//import java.util.Date;

import java.sql.Date;

public class COLLECTION5_4 {

    public static void main(String[] args) {

        /// Date and time API
        /// Date --> Utility (for normal operations), sql(for database connectivity with application (JDBC purpose) )
        /// in Java8 we have new API for this data and time
        /// from Java8 --> Joda API --> new data time API --> inside time package

//        Date d = new Date();
//        System.out.println(d); /// Date class from Util package return both date and time
//        int year =  d.getYear(); /// strike lines means deprecated and not used these days
//        System.out.println(year);
//        long timeInMs = d.getTime();
//        System.out.println(timeInMs);

        /// now we will import the Date class from SQL

        long time = 1782820362625L;
        Date d = new Date(time); /// here we have to pass the current time to get the date
        System.out.println(d); /// return only date


    }
}

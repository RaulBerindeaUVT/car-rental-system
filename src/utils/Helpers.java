package utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Helpers {
    public static long getDaysBetween(Date startDate, Date endDate) {
        return ChronoUnit.DAYS.between(
                startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }

    public static Date parseToUtilDate(String yyyyMmDd) {
        LocalDate ld = LocalDate.parse(yyyyMmDd); // expects YYYY-MM-DD
        return Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public static String printFriendlyReturnedStatus(boolean value){
        if(value){
            return "Returned";
        }else {
            return "Rented";
        }
    }
}


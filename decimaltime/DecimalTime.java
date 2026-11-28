package decimaltime;
import java.util.GregorianCalendar;

public class DecimalTime {
    public static int getDaysInYear(GregorianCalendar T) {
      return T.isLeapYear(T.get(GregorianCalendar.YEAR)) ? 366 : 365;
    }

    public static double getDecimalHourOfDay(GregorianCalendar T) {
      return T.get(GregorianCalendar.HOUR_OF_DAY) + (double) T.get(GregorianCalendar.MINUTE) / 60 + (double) T.get(GregorianCalendar.SECOND) / Math.pow(60, 2);
    }

    public static double getDecimalYear(GregorianCalendar T) {
      return T.get(GregorianCalendar.YEAR) + (double) T.get(GregorianCalendar.DAY_OF_YEAR) / getDaysInYear(T) + (double) getDecimalHourOfDay(T) / 24 / getDaysInYear(T);
    }

    public static double getDecimalDayOfYear(GregorianCalendar T) {
      return (getDecimalYear(T) - T.get(GregorianCalendar.YEAR)) * getDaysInYear(T);
    }
}

import java.lang.Math;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.time.ZoneId;
 
import coordinates.*;
import celestialbody.*;
import decimaltime.*;

public class Astroscopy {
  public static void main(String[] args) {
    
    CelestialBody sun = new CelestialBody() {
      public double getEquationOfTime(GregorianCalendar T) {
        return 229.18 * (0.000075 + 0.001868 * Math.cos(DecimalTime.getDecimalYear(T)) - 0.032077 * Math.sin(DecimalTime.getDecimalYear(T)) - 0.014615 * Math.cos(2 * DecimalTime.getDecimalYear(T)) - 0.040849 * Math.sin(2 * DecimalTime.getDecimalYear(T)));
      }

      public GeographicCoordinates getGeographicCoordinates(GregorianCalendar T) {
        double subsolarPointLatitude = Math.toDegrees(Math.toRadians(-23.44) * Math.cos(2 * Math.PI / DecimalTime.getDaysInYear(T) * (DecimalTime.getDecimalDayOfYear(T) + 10)));
        double subsolarPointLongitude = -15 * (DecimalTime.getDecimalHourOfDay(T) - 12 + this.getEquationOfTime(T) / 60);
        // Correct out-of-range longitudes.
	if (subsolarPointLongitude > 180) {
	  subsolarPointLongitude = subsolarPointLongitude - 360;
	} else if (subsolarPointLongitude < -180) {
	  subsolarPointLongitude = subsolarPointLongitude + 360;
	}

        return new GeographicCoordinates("Subsolar point", subsolarPointLatitude, subsolarPointLongitude);
      }
      
      public HorizontalCoordinates getHorizontalCoordinates(GeographicCoordinates observerLocation, GregorianCalendar T) {
        GeographicCoordinates subsolarPoint = this.getGeographicCoordinates(T);
        double elevation = 90 - Math.sqrt(Math.pow(observerLocation.latitude - subsolarPoint.latitude, 2) + Math.pow(observerLocation.longitude - subsolarPoint.longitude, 2));

        double eastComponent = Math.cos(Math.toRadians(subsolarPoint.latitude)) * Math.sin(Math.toRadians(subsolarPoint.longitude) - Math.toRadians(observerLocation.longitude));
	double northComponent = Math.cos(Math.toRadians(observerLocation.latitude)) * Math.sin(Math.toRadians(subsolarPoint.latitude)) - Math.sin(Math.toRadians(observerLocation.latitude)) * Math.cos(Math.toRadians(subsolarPoint.latitude)) * Math.cos(Math.toRadians(subsolarPoint.longitude) - Math.toRadians(observerLocation.longitude));
	double upComponent = Math.sin(Math.toRadians(observerLocation.latitude)) * Math.sin(Math.toRadians(subsolarPoint.latitude)) + Math.cos(Math.toRadians(observerLocation.latitude)) * Math.cos(Math.toRadians(subsolarPoint.latitude)) * Math.cos(Math.toRadians(subsolarPoint.longitude) - Math.toRadians(observerLocation.longitude));
	double azimuth = Math.toDegrees(Math.atan2(eastComponent, northComponent));
	azimuth += azimuth < 0 ? 360 : 0;
	elevation = Math.toDegrees(upComponent);

        return new HorizontalCoordinates("Sun", elevation, azimuth);
      }
    };

    GregorianCalendar T = new GregorianCalendar(TimeZone.getTimeZone(ZoneId.of("GMT+4")));
    GeographicCoordinates observerLocation = new GeographicCoordinates("observer", 24, 54);

    observerLocation.printReport();
    sun.getGeographicCoordinates(T).printReport();
    sun.getHorizontalCoordinates(observerLocation, T).printReport();
  }
}

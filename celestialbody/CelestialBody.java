package celestialbody;

import java.util.GregorianCalendar;
import coordinates.*;

public abstract class CelestialBody {
  // Get the coordinates of the point on Earth where the Body appears to be directly overhead.
  public abstract GeographicCoordinates getGeographicCoordinates(GregorianCalendar T);
  // Get the celestial coordinates of the Body.
  public abstract HorizontalCoordinates getHorizontalCoordinates(GeographicCoordinates observerLocation, GregorianCalendar T);
}

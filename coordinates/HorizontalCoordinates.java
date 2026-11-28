package coordinates;

import sexagesimal.Sexagesimal;

public class HorizontalCoordinates extends Coordinates {
  public String name;
  public double elevation, azimuth;
  public boolean dark;

  public void printReport() {
    Sexagesimal sexagesimalElevation = new Sexagesimal(this.elevation);
    Sexagesimal sexagesimalAzimuth = new Sexagesimal(this.azimuth);
    System.out.println("Horizontal report for....." + name);
    System.out.println("  Elevation..............." + (dark ? "dark" : sexagesimalElevation.toPretty()));
    System.out.println("  Azimuth................." + (dark ? "dark" : sexagesimalAzimuth.toPretty()));
  }

  public HorizontalCoordinates(String name, double elevation, double azimuth) {
    this.name = name;
    this.elevation = elevation;
    this.azimuth = azimuth;
    // Astronomical twilight 
    this.dark = elevation < -18;
  }
}

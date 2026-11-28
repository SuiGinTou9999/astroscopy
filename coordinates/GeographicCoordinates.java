package coordinates;

import sexagesimal.Sexagesimal;
// A point on Earth,
// See: https://en.wikipedia.org/wiki/Geographic_coordinate_system#Latitude_and_longitude
public class GeographicCoordinates extends Coordinates {
  public String name;
  public double latitude, longitude;

  public void printReport() {
    Sexagesimal sexagesimalLatitude = new Sexagesimal(this.latitude);
    Sexagesimal sexagesimalLongitude = new Sexagesimal(this.longitude);
    System.out.println("Geographic report for....." + name);
    System.out.println("  Latitude................" + sexagesimalLatitude.toPretty());
    System.out.println("  Longitude..............." + sexagesimalLongitude.toPretty());
  }

  public GeographicCoordinates(String name, double latitude, double longitude) {
    this.name = name;
    this.latitude = latitude;
    this.longitude = longitude;
  }
}

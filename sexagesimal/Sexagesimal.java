package sexagesimal;

import java.lang.Math.*;

public class Sexagesimal {
  public int hour, minute, second;

  public String toPretty() {
    return this.hour + "\u00B0" + this.minute + "\u02B9" + this.second + "\u02BA";
  }

  public Sexagesimal(double hour) {
    int inSeconds = (int) Math.round(hour * 60 * 60);
    this.second = Math.abs(inSeconds % 60);
    this.minute = Math.abs((inSeconds / 60) % 60);
    this.hour = (inSeconds / 60) / 60;
  }

  public Sexagesimal(int hour, int minute, int second) {
    this.hour = hour;
    this.minute = minute;
    this.second = second;
  }
}

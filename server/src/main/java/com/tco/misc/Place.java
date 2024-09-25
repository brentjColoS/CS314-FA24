package com.tco.misc;
import java.util.HashMap;
import static java.lang.Math.toRadians;
import com.tco.misc.GeographicCoordinate;

public class Place extends HashMap<String,String> implements GeographicCoordinate {

  public Place() {}

  public Place (String lat, String lon) {
    this.put("latitude", lat);
    this.put("longitude", lon);
  }

  public double latRadians() {
    return Math.toRadians(Double.valueOf(this.get("latitude")));
  }
  public double lonRadians() {
    return Math.toRadians(Double.valueOf(this.get("longitude")));
  }
  
}

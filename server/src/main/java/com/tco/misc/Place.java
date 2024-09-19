package com.tco.request;
import java.util.HashMap;
import java.lang.Math;
import com.tco.misc.GeographicCoordinate;

public class Place extends HashMap<String,String> implements GeographicCoordinate {
  
  private Double lat;
  private Double lon;

  Place (String lat, String lon) {
    Place(Double.parseDouble(lat), Double.parseDouble(lon));
  }

  Place (double lat, double lon) {
    this.lat = lat;
    this.lon = lon;
  }

  public Double latRadians() {
    Double latInRadians = this.lat * Math.PI / 180;
    return latInRadians;
  }
  public Double lonRadians() {
    Double lonInRadians = this.lon * Math.PI /180;
    return lonInRadians;
  }
  
}

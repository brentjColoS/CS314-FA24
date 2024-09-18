package com.tco.request;
import java.util.ArrayList;

public class Place extends HashMap<String,String> implements GeographicCoordinate {
  
  private Double lat;
  private Double lon;

  public Double latRadians() {
    Double LatInRadians = this.lat * Math.PI / 180;
    return LatInRadians;
  }
  public Double lonRadians() {
    Double LonInRadians = this.lon * Math.PI /180;
    return LonInRadians;
  }
  
}

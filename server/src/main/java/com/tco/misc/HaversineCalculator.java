package com.tco.misc; 
import java.lang.Math;
import com.tco.misc.DistanceCalculator;
import com.tco.misc.Place;

public class HaversineCalculator implements DistanceCalculator {

    //constructor
    public HaversineCalculator(){
        //Build
    }

    public Double haversineCalculator(Double lat1, Double lon1, Double lat2, Double lon2){
        //Build

        Place place1 = new Place(lat1, lon1);
        Place place2 = new Place(lat2, lat1); 

        Double diffLat = place2.latRadians() - place1.latRadians();
        Double diffLon = place2.lonRadians() - place1.lonRadians();

        Double lat1InRadians = place1.latRadians();
        Double lat2InRadians = place2.latRadians();

        Double a = Math.pow(Math.sin(diffLat / 2), 2) + Math.pow(Math.sin(diffLon / 2), 2) * Math.cos(lat1InRadians) * Math.cos(lat2InRadians);
        Double rad = 6371.0;
        Double c = 2 * Math.asin(Math.sqrt(a));

        return rad * c;
    }
    
    public static Long between (GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {
        return 0L;
    }

}

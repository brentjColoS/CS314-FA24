package com.tco.misc;
import com.tco.misc.Place;
import com.tco.misc.DistanceCalculator;
import java.lang.Math;

public class VincentyCalculator implements DistanceCalculator {

    //constructor
   static public Long between(GeographicCoordinate from, GeographicCoordinate to, double earthRadius) {

        double lat1 = from.latRadians();
        double lon1 = from.lonRadians();
        double lat2 = to.latRadians();
        double lon2 = to.lonRadians();

        double semiMajorAxisMT = earthRadius; 
        Double semiMinorAxisMT = earthRadius; 
        Double flattening = 1 / 298.257223563;
        Double errorTolerence = 1e-12;
  
        Double U1 = Math.atan((1 - flattening) * Math.tan(place1.latRadians()));
        Double U2 = Math.atan((1 - flattening) * Math.tan(place2.latRadians()));
  
        Double sinU1 = Math.sin(U1);
        Double cosU1 = Math.cos(U1);
        Double sinU2 = Math.sin(U2);
        Double cosU2 = Math.cos(U2);
  
        Double lonDifference = lon2 - lon1;
        Double previousLonDifference;
  
        Double sinSigma, cosSigma, sigma, sinAlpha, cosSqAlpha, cos2SigmaM;
  
        do {
          sinSigma = Math.sqrt(Math.pow(cosU2 * Math.sin(lonDifference), 2) + Math.pow(cosU1 * sinU2 - sinU1 * cosU2 * Math.cos(lonDifference), 2));
          cosSigma = sinU1 * sinU2 + cosU1 * cosU2 * Math.cos(lonDifference);
          sigma = Math.atan2(sinSigma, cosSigma);
          sinAlpha = cosU1 * cosU2 * Math.sin(lonDifference) / sinSigma;
          cosSqAlpha = 1 - Math.pow(sinAlpha, 2);
          cos2SigmaM = cosSigma - 2 * sinU1 * sinU2 / cosSqAlpha;
          if (Double.isNaN(cos2SigmaM)) {
            cos2SigmaM = 0;
          }
          previousLonDifference = lonDifference;
          Double C = flattening / 16 * cosSqAlpha * (4 + flattening * (4 - 3 * cosSqAlpha));
          lonDifference = Math.toRadians(lon2 - lon1) + (1 - C) * flattening * sinAlpha * (sigma + C * sinSigma * (cos2SigmaM + C * cosSigma * (-1 + 2 * Math.pow(cos2SigmaM, 2))));
  
        } while (Math.abs(lonDifference - previousLonDifference) > errorTolerence);
  
        Double uSq = cosSqAlpha * (Math.pow(semiMajorAxisMT, 2) - Math.pow(semiMinorAxisMT, 2)) / Math.pow(semiMinorAxisMT, 2);
  
        Double a = 1 + uSq / 16384 * (4096 + uSq * (-768 + uSq * (320 - 175 * uSq)));
        Double b = uSq / 1024 * (256 + uSq * (-128 + uSq * (74 - 47 * uSq)));
  
        Double deltaSigma = b * sinSigma * (cos2SigmaM + b / 4 * (cosSigma * (-1 + 2 * Math.pow(cos2SigmaM, 2)) - b / 6 * cos2SigmaM * (-3 + 4 * Math.pow(sinSigma, 2)) * (-3 + 4 * Math.pow(cos2SigmaM, 2))));
  
        Double distanceMT = semiMinorAxisMT * a * (sigma - deltaSigma);
  
        double result =  distanceMT / 1000;

      return Double.longValue(result); 
      
    }

}

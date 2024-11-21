package com.tco.misc;

import com.tco.misc.Place;
import com.tco.misc.Places;
import com.tco.misc.Distances;
import com.tco.misc.GeographicCoordinate;

import java.util.Arrays;
import java.util.Comparator;

import com.tco.misc.CalculatorFactory;
import com.tco.misc.DistanceCalculator;

public class GeographicLocations {

    private DistanceCalculator calc; 
    private Distances nearDistances;
    private double earthRad; 


    // Not sure if this did anything useful, but changed constructor order so that the two required
    // constructors, match and limit, come before the non-required ones. 
    public Places find (String match, int limit, String[] type, String[] where) {
        Places matchedPlace = new Places();
        try{
            //query for places that match criteria.
            String query=Select.match(match, limit);
            Places allPlaces= Database.places(query);

            //Checks for places depending on the matched name string. 
            for(Place place: allPlaces){
                boolean matchedName=place.get("name") != null && place.get("name").toLowerCase().contains(match.toLowerCase());
                boolean matchedType= (type == null || type.length == 0) || containsIgnoreCase(type, place.get("type"));
                boolean matchWhere = (where == null || where.length == 0) || containsIgnoreCase(where, place.get("region"));

                if (matchedName && matchedType && matchWhere){
                    matchedPlace.add(place);
                }
                if (matchedPlace.size()>=limit){
                    break;
                }
            }
        } catch (Exception e){
            System.err.println("Exception: "+ e.getMessage());
        }
        return matchedPlace;
    }
    
    //Helper method that checks for type and where in an array, ignoring case sensitivity
    private boolean containsIgnoreCase(String[] array, String value){
        if (value==null) return false;
        for (String element: array){
            if (element.equalsIgnoreCase(value)){
                return true;
            }
        }
        return false;
    }

    // Updated found to first form the SQL statement in Select.match, and then call places
    // to query the database 
    public Integer found (String match, String[] type, String[] where) {
        Integer numMatchedPlace = 0; 
        try {
            String sql = Select.match(match, 0); 
            Places countPlaces = Database.places(sql); 
            numMatchedPlace = countPlaces.size(); 

        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage()); 
        }
        return numMatchedPlace;
    }

    // TODO: this does not account for wrapping around the poles yet, will need to implement at some point 
    public Places near (Place place, long distance, double earthRadius, String formula, int limit) {

        try {
            // get latitude and longitude of target place
            double targetLat = Double.parseDouble(place.get("latitude")); 
            double targetLong = Double.parseDouble(place.get("longitude"));

            // latitude and longitude shifted for radius calculation
            double targetLatShifted = targetLat + 1; 
            double targetLongShifted = targetLong + 1; 

            // Create new place objects with shifted latitude and longitudes 
            Place latPlace = new Place(String.valueOf(targetLatShifted), String.valueOf(targetLong)); 
            Place longPlace = new Place(String.valueOf(targetLat), String.valueOf(targetLongShifted)); 

            // distance calculator with specified formula
            calc = CalculatorFactory.get(formula); 

            this.earthRad = earthRadius; 
            // Find change of latitude with given and shifted coordinates
            Long unitOfLatitude = calc.between(place, latPlace, earthRadius); 
            double latitudeDelta =(double) distance / unitOfLatitude; 
            double latMinusDelta = Math.max(targetLat - latitudeDelta, -90);
            double latPlusDelta = Math.min(targetLat + latitudeDelta, 90); 

            // Find change of longitude with given and shifted coordinates
            Long unitOfLongitude = calc.between(place, longPlace, earthRadius); 
            double longitudeDelta = (double) distance / unitOfLongitude; 
            double longMinusDelta = targetLong - longitudeDelta;
            double longPlusDelta = targetLong + longitudeDelta; 

            // query for near places based on calculated scaled ranges 
            Places nearPlaces = Database.places(Select.near(limit, latMinusDelta, latPlusDelta, longMinusDelta, longPlusDelta));

            // checks to make sure its within distance limits (without this - tests were giving us 1 or 2 miles over distance)
            Places filteredPlaces = new Places();
            for (Place targetPlace: nearPlaces){
                Long calculatedDistance= calc.between(place, targetPlace, earthRadius);

                //adds it to actualPlaces if its within given distance
                if (calculatedDistance<=distance){
                    filteredPlaces.add(targetPlace);
                }
            }

            // orders places based on ascending distances 
            Places orderedNearPlaces = nearOrganizer(place, filteredPlaces); 

            // return list of size limit
            if (orderedNearPlaces.size() > limit) {
                Places temp = new Places(); 
                for (int i = 0; i < limit; i++) {
                    temp.add(orderedNearPlaces.get(i)); 
                }
                orderedNearPlaces.clear();
                orderedNearPlaces.addAll(temp); 
            }
            return orderedNearPlaces;

        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage()); 
        }
        return null; 
    }

    public Distances distances (Place place, Places places) {
        Distances calculatedDistance = new Distances();

        if (places.size() > 0) {
            for (Place targetPlace : places){
                Long distance = calc.between(place, targetPlace, this.earthRad);
                calculatedDistance.add(distance);
            }
            return calculatedDistance;
        }
        else {
            Distances nullDistances = new Distances(); 
            return nullDistances; 
        }
    }

    // Helper method to organize places list based on ascending order of distance from target place 
    public Places nearOrganizer(Place place, Places places) {
        places.sort((p1, p2) -> {
            Long distance1 = calc.between(place, p1, this.earthRad);
            Long distance2 = calc.between(place, p2, this.earthRad); 
            return distance1.compareTo(distance2); 
        });
        return places; 
    }
}
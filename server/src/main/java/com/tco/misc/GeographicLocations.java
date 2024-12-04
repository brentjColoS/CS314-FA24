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
                boolean matchedName = place.get("name") != null && place.get("name").toLowerCase().contains(match.toLowerCase());
                boolean matchedType = (type == null || type.length == 0) || containsIgnoreCase(type, place.get("type"));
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
        if (value == null) return false;
        for (String element : array){
            if (value.toLowerCase().contains(element.toLowerCase())){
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

    public Places near(Place place, long distance, double earthRadius, String formula, int limit) {
        try {
            Places nearPlaces = new Places(); 
            // Get latitude and longitude of target place
            double targetLat = Double.parseDouble(place.get("latitude"));
            double targetLong = Double.parseDouble(place.get("longitude"));
    
            // Create shifted coordinates for radius calculation
            double targetLatShifted = targetLat + 1;
            double targetLongShifted = targetLong + 1;
    
            // Create new Place objects with shifted latitudes and longitudes
            Place latPlace = new Place(String.valueOf(targetLatShifted), String.valueOf(targetLong));
            Place longPlace = new Place(String.valueOf(targetLat), String.valueOf(targetLongShifted));
    
            // Use Calculator based on specified formula
            calc = CalculatorFactory.get(formula);
            this.earthRad = earthRadius;
    
            // Calculate latitude and longitude deltas
            double latitudeDelta = calculateDelta(place, latPlace, distance, true);
            double longitudeDelta = calculateDelta(place, longPlace, distance, false);

            // Calculate latitudinal and longitudinal range limits
            double latMinusDelta = Math.max(targetLat - latitudeDelta, -90);
            double latPlusDelta = Math.min(targetLat + latitudeDelta, 90);
            double longMinusDelta = targetLong - longitudeDelta;
            double longPlusDelta = targetLong + longitudeDelta;

            // Checks if target latitudes are near poles 
            if (targetLat > 85 || targetLat < -85) {
                return nearPoles(place, distance, limit, latMinusDelta, latPlusDelta);
            }

            // Checks if longitudes are > 180 or < 180 and recalculates coordinates in [-180, 180] range if so
            longMinusDelta = longCheck(longMinusDelta);
            longPlusDelta = longCheck(longPlusDelta); 

            // Checks if coordinates cross dateline. If it does, sources database in two sections to account for crossing
            if (longMinusDelta > longPlusDelta) {
                Places placesOne = Database.places(Select.near(limit, latMinusDelta, latPlusDelta, longMinusDelta, 180));
                Places placesTwo = Database.places(Select.near(limit, latMinusDelta, latPlusDelta, -180, longPlusDelta));
                // Combining both lists into one
                nearPlaces.addAll(placesOne); 
                nearPlaces.addAll(placesTwo); 

            } else {
                // Find nearby places within the calculated range
                nearPlaces = Database.places(Select.near(limit, latMinusDelta, latPlusDelta, longMinusDelta, longPlusDelta));
            }
            // Filter places by distance
            Places filteredPlaces = filterPlacesByDistance(place, nearPlaces, distance);
            // Sort places by distance
            Places orderedNearPlaces = nearOrganizer(place, filteredPlaces);
            // Limit the number of places returned
            return limitPlaces(orderedNearPlaces, limit);
    
        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage());
            return null;
        }
    }

    // Helper method to recalculate coordinates in [-180, 180] range
    public double longCheck(double longitude) {
        if (longitude < -180) {
            longitude = longitude + 360; 
        }
        else if (longitude > 180) {
            longitude = longitude - 360;
        }
        return longitude; 
    }

    // Helper method for poles
    // Sources through entire longitudes values since longs converge at poles 
    public Places nearPoles(Place place, long distance, int limit, double lat1, double lat2) {
        try {
            Places nearPolePlaces = Database.places(Select.near(limit, lat1, lat2, -180, 180));
            Places filteredPlaces = filterPlacesByDistance(place, nearPolePlaces, distance);
            Places orderedNearPlaces = nearOrganizer(place, filteredPlaces);
            return limitPlaces(orderedNearPlaces, limit);
        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage());
            return null;
        }
    }
    
    // Helper method to calculate latitude or longitude delta
    private double calculateDelta(Place place, Place shiftedPlace, long distance, boolean isLatitude) {
        Long unitOfDistance = calc.between(place, shiftedPlace, earthRad);
        return (double) distance / unitOfDistance;
    }
    
    // Helper method to filter places by distance
    private Places filterPlacesByDistance(Place place, Places nearPlaces, long distance) {
        Places filteredPlaces = new Places();
        for (Place targetPlace : nearPlaces) {
            Long calculatedDistance = calc.between(place, targetPlace, earthRad);
            if (calculatedDistance <= distance) {
                filteredPlaces.add(targetPlace);
            }
        }
        return filteredPlaces;
    }
    
    // Helper method to limit the number of places returned
    private Places limitPlaces(Places orderedNearPlaces, int limit) {
        Places limitedPlaces = new Places();
        for (int i = 0; i < Math.min(orderedNearPlaces.size(), limit); i++) {
            limitedPlaces.add(orderedNearPlaces.get(i));
        }
        return limitedPlaces;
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
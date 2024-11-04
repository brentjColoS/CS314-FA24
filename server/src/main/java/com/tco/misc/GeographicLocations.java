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


    public Places find (String match, String[] type, String[] where, int limit) {
        Places matchedPlace = new Places();
        try{
            //query for places that match criteria.
            String query=Select.match(match, limit);
            Places allPlaces= Database.places(query);

            //Checks for places depending on the matched name string. 
            //unsure if i should call the name like this but its what made sense to me so double check pls
            for(Place place: allPlaces){
                if (place.get("name").toLowerCase().contains(match.toLowerCase())){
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

    public Integer found (String match, String[] type, String[] where) {
        Integer numMatchedPlace = 0;
        try{
            Places allPlaces= Database.places(match);

            for(Place place: allPlaces){
                if (place.get("name").toLowerCase().contains(match.toLowerCase())){
                    numMatchedPlace++;
                }
            }
        } catch (Exception e){
            System.err.println("Exception: "+ e.getMessage());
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
            calc = CalculatorFactory.checkFormulaReturnCalc(formula); 

            this.earthRad = earthRadius; 
            // Find change of latitude with given and shifted coordinates
            Long unitOfLatitude = calc.between(place, latPlace, earthRadius); 
            double latitudeDelta =(double) distance / unitOfLatitude; 
            double latMinusDelta = targetLat - latitudeDelta;
            double latPlusDelta = targetLat + latitudeDelta; 

            // Find change of longitude with given and shifted coordinates
            Long unitOfLongitude = calc.between(place, longPlace, earthRadius); 
            double longitudeDelta = (double) distance / unitOfLongitude; 
            double longMinusDelta = targetLong - longitudeDelta;
            double longPlusDelta = targetLong + longitudeDelta; 

            // query for near places based on calculated scaled ranges 
            Places nearPlaces = Database.places(Select.near(limit, latMinusDelta, latPlusDelta, longMinusDelta, longPlusDelta));
            
            //filters places based on distance calc
            Places actualPlaces = new Places();
            for (Place targetPlace: nearPlaces){
                Long calculatedDistance= calc.between(place, targetPlace, earthRadius);

                //adds it to actualPlaces if its within given distance
                if (calculatedDistance<=distance){
                    actualPlaces.add(targetPlace);
                }
            }
            return actualPlaces; 


        } catch (Exception e) {
            System.err.println("Exception: " + e.getMessage()); 
        }
        return null; 
    }

    public Distances distances (Place place, Places places) {
        Distances calculatedDistance = new Distances();
        for (Place targetPlace : places){
            Long distance = calc.between(place, targetPlace, this.earthRad);
            calculatedDistance.add(distance);
        }
        return calculatedDistance;
    }

    //Helper methods below:

    public Places nearOrganizer (Places places, Distances distances){
        Integer[] indices = new Integer[distances.size()];
        for (int i = 0; i < distances.size(); i++){
            indices[i] = i;
        }

        // Sort indices based on corresponding distances
        Arrays.sort(indices, new Comparator<Integer>() {
            @Override
            public int compare(Integer index1, Integer index2) {
                return Long.compare(distances.get(index1), distances.get(index2));
            }
        });

        // Rearrange Places based on sorted indices
        Places sortedPlaces = new Places();
        for (int index : indices) {
            sortedPlaces.add(places.get(index));
        }

        return sortedPlaces;
    }

}
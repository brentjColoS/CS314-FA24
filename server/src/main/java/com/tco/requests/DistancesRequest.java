package com.tco.requests;

import java.util.List;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private List<Double> distances;
    private List<String> places;
    private List<String> formulas;

    @Override
    public void buildResponse() {
        distances = new ArrayList<>();
        places = new ArrayList<>();
        formulas = new ArrayList<>();
        //TODO add in formulas when they are built!
        //formulas.add("haversine");
        noPlaceChecker(places);
        log.trace("buildResponse -> {}", this);
    }

  /* The following methods exist only for testing purposes and are not used
  during normal execution, including the constructor. */

    public void ConfigRequest() {
        this.requestType = "DistancesRequest";
    }

    public List<Double> getDistances() {
        return distances;
    }

    public void setDistances(List<Double> distanceList) {
        distances = distanceList;
    }

    public List<String> getPlaces() {
        return places;
    }

    public void setPlaces(List<String> placesList) {
        places = placesList;
    }

    public boolean validFormula(String formula){
        return formulas.contains(formula);
    }

    public boolean noPlaceChecker(List<String> places){
        if(places.isEmpty() == true){
            places.add("None found.");
            return true;
        } else {
            return false;
        }
    }
}

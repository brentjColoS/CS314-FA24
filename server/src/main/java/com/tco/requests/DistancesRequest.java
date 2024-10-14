package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;
import com.tco.misc.BadRequestException;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    // instance variables
    private String formula;
    private Places places;
    private Double earthRadius;
    private Distances distances;

    @Override
    public void buildResponse() throws BadRequestException {        
        buildDistances();
        log.trace("buildResponse -> {}", this);
    }

    public void buildDistances() throws BadRequestException {
        // if places has more than one place, build distances list
        if (places.size() > 0) {
            // Find which calculator to use with CalculatorFactory get method
            DistanceCalculator calculator = CalculatorFactory.get(formula);

            // For place in places call calculator.between on that place and the next
            // and add to distances
            for (int i = 0; i < places.size() - 1; i++) {
                distances.add(calculator.between(places.get(i), places.get(i+1), earthRadius));
            }
            // Add distance between last place and first
            distances.add(calculator.between(places.get(places.size() - 1), places.get(0), earthRadius));
        }
    }

  /* The following methods exist only for testing purposes and are not used
  during normal execution, including the constructor. */

    public DistancesRequest() {
        this.requestType = "distances";
        this.formula = null;
        this.places = new Places();
        this.earthRadius = 10000.0;
        this.distances = new Distances();
    }
    public DistancesRequest(String formula, Places places, Double earthRadius, Distances distances) {
        this.requestType = "distances";
        this.formula = formula;
        this.places = places;
        this.earthRadius = earthRadius;
        this.distances = distances;
    }

    public String getFormula() {
        return this.formula;
    }

    public double getEarthRadius() {
        return this.earthRadius;
    }

    public Places getPlaces() {
        return this.places;
    }

    public Distances getDistances() {
        return this.distances;
    }

}

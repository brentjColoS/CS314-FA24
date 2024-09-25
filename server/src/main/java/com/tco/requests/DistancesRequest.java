package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    // instance variables
    private String formula;
    private Places places;
    private Double earthRadius;
    private Distances distances;

    @Override
    public void buildResponse() {        
        distances = new Distances();
        buildDistances();
        log.trace("buildResponse -> {}", this);
    }

    public void buildDistances() {
        // if places has more than one place, build distances list
        if (places.size() > 1) {
            // Find which calculator to use
            DistanceCalculator calculator = buildCalculator();
        
            // TODO loop through places, call calculator
            // on each pair of places and add dist to list
        }
    }

    public DistanceCalculator buildCalculator() {
        // Formula switch case
        String formattedFormula = formula.toLowerCase();
        if (formattedFormula.contains("vincenty")) {
            log.info("Using Vincenty for distance calculations.");
            return new VincentyCalculator();
        } else if (formattedFormula.contains("haversine")) {
            log.info("Using Haversine for distance calculations.");
            return new HaversineCalculator();
        } else if (formattedFormula.contains("cosine")) {
            log.info("Using Cosines for distance calculations.");
            return new CosinesCalculator();
        } else {
            log.warn("Unknown formula input '{}', defaulting to Vincenty.", formula);
            return new VincentyCalculator();
        }
    }

  /* The following methods exist only for testing purposes and are not used
  during normal execution, including the constructor. */

    public DistancesRequest() {
        this.formula = "vincenty";
        this.places = new Places();
        this.earthRadius = 3958.8;
        this.distances = new Distances();
    }
    public DistancesRequest(String formula, Places places, Double earthRadius, Distances distances) {
        this.formula = formula;
        this.places = places;
        this.earthRadius = earthRadius;
        this.distances = distances;
    }
    
}
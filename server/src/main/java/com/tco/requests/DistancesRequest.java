package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.Distances;
import com.tco.misc.Places;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    //private final Places places;
    private String formula;
    private Places places;
    private Double earthRadius;
    //private Distances distances; Needs Distances implementation
    private Distances distances;

    @Override
    public void buildResponse() {        
        distances = new Distances();
        // Need to implement filling distances for places

        // Test if Places is empty, if so return distance 0
        if (places == null || places.isEmpty()) {
            distances.add(0L);
        }

        // Formula switch case
        String formattedFormula = formula.toLowerCase();
        //TODO Implement calculator calls for each formula
        if (formattedFormula.contains("vincenty")) {
            log.info("Using Vincenty for distance calculations.");

        } else if (formattedFormula.contains("haversine")) {
            log.info("Using Haversine for distance calculations.");

        } else if (formattedFormula.contains("cosine")) {
            log.info("Using Cosine for distance calculations.");

        } else {
            log.warn("Unknown formula input '{}', defaulting to Vincenty.", formula);

        }

        log.trace("buildResponse -> {}", this);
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
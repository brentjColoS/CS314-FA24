package com.tco.requests;

import java.util.List;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;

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
        if(places == null || places.isEmpty()){
            distances.add(0L);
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
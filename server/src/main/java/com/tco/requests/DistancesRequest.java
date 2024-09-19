package com.tco.requests;

import java.util.List;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    //private final Places places;
    private final List<String> places_PLACEHOLDER;
    private final Double earthRadius;
    private final String formula;
    //private Distances distances; Needs Distances implementation
    private List<Double> distances_PLACEHOLDER;

    @Override
    public void buildResponse() {
        places_PLACEHOLDER = new ArrayList<>();
        earthRadius = 6357;
        formula = "Vincenty";
        distances_PLACEHOLDER = new ArrayList<>();
        
        //distances = buildDistanceList();
        if(places_PLACEHOLDER.isEmpty() || places_PLACEHOLDER == null){
        //TODO the if statement needs clarification depending on object places
            //TODO need to wait for Distances object to be built to properly implement this
            distances_PLACEHOLDER = null;
        }
        log.trace("buildResponse -> {}", this);
    }

  /* The following methods exist only for testing purposes and are not used
  during normal execution, including the constructor. */

    // private Distances buildDistanceList() {
    //     Distances distances = new Distances();
    //     //TODO Waiting for distances object
    // }
}

package com.tco.requests;

import com.tco.misc;
import java.util.List;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private final Places places;
    private final Double earthRadius;
    private final String formula;
    //private Distances distances; Needs Distances implementation

    @Override
    public void buildResponse() {
        //distances = buildDistanceList();
        if(places.isEmpty() || places == null){
        //TODO the if statement needs clarification depending on object places
            //TODO need to wait for Distances object to be built to properly implement this
            //distances = null;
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

package com.tco.requests;
import com.tco.misc.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TourRequest extends Request{

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String formula;
    private Places places;
    private Double earthRadius;
    private Distances distances;
    private Double response;
    //private TourRequest tour;

    @Override
    public void buildResponse() {
        log.trace("buildResponse -> {}", this);
    }

    public void buildTour(Distances distances) {
        
    }

}

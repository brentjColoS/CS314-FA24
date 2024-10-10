package com.tco.requests;
import com.tco.misc.*;

import java.time.Duration;
import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TourRequest extends Request{

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String formula;
    private Places places;
    private Double earthRadius;
    private Double response;

    @Override
    public void buildResponse() {
        long speed;
        Instant start = Instant.now();
        TourConstruction optimizer = OptimizerFactory.get(places.size(), response);
        this.places = optimizer.construct(places, earthRadius, formula, response);
        Instant end = Instant.now();
        Duration timeElapsed = Duration.between(start, end);
        speed = timeElapsed.toMillis();
        log.info("Time elapsed: {} milliseconds", speed);
        log.trace("buildResponse -> {}", this);
    }

    // Methods below here will not be used except within testing

    // creating getters for all variables
    public String getFormula(){
        return formula;
    }
    public Places getPlaces(){
        return places;
    }
    public Double getEarthRadius(){
        return earthRadius;
    }
    public Double getResponse(){
        return response;
    }
    // public long getSpeed(){
    //     return speed;
    // }
}

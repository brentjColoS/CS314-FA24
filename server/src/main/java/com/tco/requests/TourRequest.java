package com.tco.requests;
import java.time.Duration;
import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.OptimizerFactory;
import com.tco.misc.Places;
import com.tco.misc.TourConstruction;

public class TourRequest extends Request{

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String formula;
    private Places places;
    private Double earthRadius;
    private Double response;
    private long speed;

    @Override
    public void buildResponse() {
        Instant start = Instant.now();
        TourConstruction optimizer = OptimizerFactory.get(places.size(), response);
        this.places = optimizer.construct(places, earthRadius, formula, response);
        Instant end = Instant.now();
        Duration timeElapsed = Duration.between(start, end);
        this.speed = timeElapsed.toMillis();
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
    public long getSpeed(){
        return speed;
    }
}

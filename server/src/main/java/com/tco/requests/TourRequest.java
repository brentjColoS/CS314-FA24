package com.tco.requests;
import com.tco.misc.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TourRequest extends Request{

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String formula;
    private Places places;
    private Double earthRadius;
    private Double response;

    @Override
    public void buildResponse() throws BadRequestException {
        TourConstruction optimizer = OptimizerFactory.get(places.size(), response);
        this.places = optimizer.construct(places, earthRadius, formula, response);
        log.trace("buildResponse -> {}", this);
    }

    // Methods below here will not be used except within testing

    // constructors
    public TourRequest() {
        this.requestType = "tour";
        this.formula = "vincenty";
        this.places = new Places();
        this.earthRadius = 1.0;
        this.response = 1.0;
    }

    public TourRequest(String formula, Places places, double earthRadius, double response) {
        this.requestType = "tour";
        this.formula = formula;
        this.places = places;
        this.earthRadius = earthRadius;
        this.response = response;
    }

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
}

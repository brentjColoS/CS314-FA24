package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;

public class NearRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private Place place;
    private int distance;
    private Double earthRadius;
    private String formula;
    private int limit;
    private Places places;
    private Distances distances;

    @Override
    public void buildResponse() throws BadRequestException {
        GeographicLocations locations = new GeographicLocations();
        this.places = locations.near(place, distance, earthRadius, formula, limit);
        this.places = locations.nearOrganizer(places, distances);
        // distances is giving null pointer error so postman tests are going through as 500.
        // this.distances = locations.distances(place, places);
        log.trace("buildResponse -> {}", this);
    }

    /* The following methods exist only for testing purposes and are not used
    during normal execution, including the constructor. */

    public NearRequest() {
        this.requestType = "near";
        this.place = new Place();
        this.distance = 0;
        this.earthRadius = 10000.0;
        this.formula = null;
        this.limit = 0;
        this.places = new Places();
        this.distances = new Distances();

    }

    public NearRequest(Place place, int distance, Double earthRadius, int limit, Places places, Distances distances, String formula){
        this.requestType = "near";
        this.place = place;
        this.distance = distance;
        this.earthRadius = earthRadius;
        this.formula = formula;
        this.limit = limit;
        this.places = places;
        this.distances = distances;
    }

    public Place getPlace(){ return this.place; }

    public int getDistance(){ return this.distance; }

    public Double getEarthRadius(){ return this.earthRadius; }

    public String getFormula(){ return this.formula; }

    public int getLimit(){ return this.limit; }

    public Places getPlaces(){ return this.places; }

    public Distances getDistances(){ return this.distances; }

}

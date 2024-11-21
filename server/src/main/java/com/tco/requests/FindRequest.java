package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;
import com.tco.misc.BadRequestException;

import java.util.List;

public class FindRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String match;
    private String[] type;
    private String[] where;
    private int limit;
    private int found;
    private Places places;


    @Override
    public void buildResponse() throws BadRequestException {
        if (type != null || where != null) {
            throw new BadRequestException("Error: Bad request, Type and Where are not yet supported.");
        }
        GeographicLocations locations = new GeographicLocations();
        this.found = locations.found(match, type, where); 
        this.places = locations.find(match, limit, type, where);
        log.trace("buildResponse -> {}", this);
    }

    /* The following methods exist only for testing purposes and are not used
    during normal execution, including the constructor. */
    public FindRequest(String match, String[] type, String[] where, int limit, int found, Places places){
        this.requestType = "find";
        this.match = match;
        this.type = type;
        this.where = where;
        this.limit = limit;
        this.found = found;
        this.places = places;
    }

    public String getMatch(){
        return this.match;
    }

    public String[] getType(){
        return this.type;
    }

    public String[] getWhere(){
        return this.where;
    }

    public int getLimit(){
        return this.limit;
    }

    public int getFound(){
        return this.found;
    }

    public Places getPlaces(){
        return this.places;
    }
}

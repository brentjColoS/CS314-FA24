package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;
import com.tco.misc.BadRequestException;

import java.util.List;

public class FindRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private String match;
    private List<String> type;
    private List<String> where;
    private int limit;
    private int found;
    private Places places;


    @Override
    public void buildResponse() throws BadRequestException {

        log.trace("buildResponse -> {}", this);
    }

    /* The following methods exist only for testing purposes and are not used
    during normal execution, including the constructor. */
    public FindRequest(String match, List<String> type, List<String> where, int limit, int found, Places places){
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

    public List<String> getType(){
        return this.type;
    }

    public List<String> getWhere(){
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

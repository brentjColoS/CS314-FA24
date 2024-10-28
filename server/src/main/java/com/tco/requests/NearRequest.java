package com.tco.requests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tco.misc.*;
import com.tco.misc.BadRequestException;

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

        log.trace("buildResponse -> {}", this);
    }

    /* The following methods exist only for testing purposes and are not used
    during normal execution, including the constructor. */
}
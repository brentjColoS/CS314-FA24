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
}
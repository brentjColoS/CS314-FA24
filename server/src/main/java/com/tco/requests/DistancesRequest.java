package com.tco.requests;

import java.util.List;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DistancesRequest extends Request {

    private static final transient Logger log = LoggerFactory.getLogger(ConfigRequest.class);

    private List<double> distances;
    private List<String> features;

    @Override
    public void buildResponse() {
        distances = new ArrayList<>();
        features = new ArrayList<>();
        features.add("haversine");
        log.trace("buildResponse -> {}", this);
    }

  /* The following methods exist only for testing purposes and are not used
  during normal execution, including the constructor. */

    public void ConfigRequest() {
        this.requestType = "distances";
    }

    public List<double> getDistances() {
        return distances;
    }

    public boolean validFeature(String feature){
        return features.contains(feature);
    }
}

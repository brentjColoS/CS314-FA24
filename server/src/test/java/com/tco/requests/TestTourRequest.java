package com.tco.requests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.tco.misc.BadRequestException;

public class TestTourRequest {

    private TourRequest tour;
    private TourRequest request;

    @BeforeEach
    public void createConfigurationForTestCases() throws BadRequestException {
        tour = new TourRequest();
        tour.buildResponse();
    }

}

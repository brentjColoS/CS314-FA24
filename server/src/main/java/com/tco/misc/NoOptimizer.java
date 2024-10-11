package com.tco.misc;

public class NoOptimizer extends TourConstruction {

    // no optimizer construct method overrides nearest neighbor and returns original places with no change
    public Places construct (Places places, double radius, String formula, double response) {
        return places;
    }

}
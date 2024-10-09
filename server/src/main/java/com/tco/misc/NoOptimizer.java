package com.tco.misc;

public class NoOptimizer extends TourConstruction {

    // no optimizer construct method simply returns existing places list without changing it
    public Places construct (Places places, double radius, String formula, double response) {
        return places;
    }

    public void improve() {}

}
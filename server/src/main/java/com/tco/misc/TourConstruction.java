package com.tco.misc;

public abstract class TourConstruction {

    private String formula;
    private Places places;
    private Double radius;
    private Double response;

    public TourConstruction(Places places, double radius, String formula, double response){

    }
    public abstract Places construct(Places places, double radius, String formula, double response);

    public abstract void improve();

}
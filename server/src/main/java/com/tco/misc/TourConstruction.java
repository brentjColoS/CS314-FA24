package com.tco.misc;

public abstract class TourConstruction {

    public abstract Places construct(Places places, double radius, String formula, double response);

    public abstract void improve();

}
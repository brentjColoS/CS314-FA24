package com.tco.misc;

public class OptimizerFactory {

    // basic get implementation that determines which Optimizer to use based only on Places length
    // Will need to be updated after benchmarks for speed are found
    public static TourConstruction get (int n, double response) {
        if (response > 0.0) {
            if (n < 1000 * response) {
                return new OneOptimizer();
            }
        }
        return new NoOptimizer();
    }
    
}
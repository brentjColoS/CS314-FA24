package com.tco.misc; 

import com.tco.misc.DistanceCalculator;
import com.tco.misc.VincentyCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.CosinesCalculator;

public class CalculatorFactory {

    public static DistanceCalculator get (String formula) {
        // return proper calculator from formula
        
        if (formula != null) {
            String formattedFormula = formula.toLowerCase();
            if (formattedFormula.contains("vincenty")) {
                return new VincentyCalculator();
            } else if (formattedFormula.contains("haversine")) {
                return new HaversineCalculator();
            } else if (formattedFormula.contains("cosine")) {
                return new CosinesCalculator();
            } else {
                return new VincentyCalculator();
            }
        } else {
            return new VincentyCalculator();
        }
    }
}

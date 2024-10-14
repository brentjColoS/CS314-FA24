package com.tco.misc; 

import com.tco.misc.DistanceCalculator;
import com.tco.misc.VincentyCalculator;
import com.tco.misc.HaversineCalculator;
import com.tco.misc.CosinesCalculator;

public class CalculatorFactory {

    public static DistanceCalculator get (String formula) {
        // return proper calculator from formula
        
        if (formula != null) {
            String formattedFormula = formatString(formula);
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

    public static String formatString(String formula) {
        String formattedFormula = formula.toLowerCase();
        return formattedFormula;
    }

}

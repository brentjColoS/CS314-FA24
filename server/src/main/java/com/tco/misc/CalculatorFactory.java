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
            return checkFormulaReturnCalc(formattedFormula);
        } else {
            return new VincentyCalculator();
        }
    }

    public static String formatString(String formula) {
        String formattedFormula = formula.toLowerCase();
        return formattedFormula;
    }

    public static DistanceCalculator checkFormulaReturnCalc(String formattedFormula) {

        if (formattedFormula.contains("vincenty")) {
            return returnVinCalc();
        } else if (formattedFormula.contains("haversine")) {
            return returnHavCalc();
        } else if (formattedFormula.contains("cosine")) {
            return returnCosCalc();
        } else {
            return returnVinCalc();
        }

    }

    public static DistanceCalculator returnVinCalc() {
        return new VincentyCalculator();
    }

    public static DistanceCalculator returnHavCalc() {
        return new HaversineCalculator();
    }

    public static DistanceCalculator returnCosCalc() {
        return new CosinesCalculator();
    }

}

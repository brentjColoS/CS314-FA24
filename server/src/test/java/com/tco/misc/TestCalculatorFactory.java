package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import com.tco.misc.BadRequestException;

public class TestCalculatorFactory {

    // Tests to make sure DistanceCalculator returns the correct formula instances
    
    @Test
    @DisplayName("tlthomas: Returned formula instance should be vincenty")
    public void testVincentyCalculatorGet() throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get("vincenty"); 
        DistanceCalculator calculatorUppercase = CalculatorFactory.get("Vincenty"); 
        DistanceCalculator calculatorCaps = CalculatorFactory.get("VINCENTY"); 
        assertTrue(calculator instanceof VincentyCalculator); 
        assertTrue(calculatorUppercase instanceof VincentyCalculator);
        assertTrue(calculatorCaps instanceof VincentyCalculator); 
    }

    @Test
    @DisplayName("tlthomas: Returned formula instance should be haversine")
    public void testHaversineCalculatorGet() throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get("haversine"); 
        DistanceCalculator calculatorUppercase = CalculatorFactory.get("Haversine"); 
        DistanceCalculator calculatorCaps = CalculatorFactory.get("HAVERSINE"); 
        assertTrue(calculator instanceof HaversineCalculator); 
        assertTrue(calculatorUppercase instanceof HaversineCalculator);
        assertTrue(calculatorCaps instanceof HaversineCalculator); 
    }

    @Test
    @DisplayName("tlthomas: Returned formula instance should be cosines")
    public void testCosinesCalculatorGet() throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get("cosines"); 
        DistanceCalculator calculatorUppercase = CalculatorFactory.get("Cosines");
        DistanceCalculator calculatorCaps = CalculatorFactory.get("COSINES");  
        assertTrue(calculator instanceof CosinesCalculator); 
        assertTrue(calculatorUppercase instanceof CosinesCalculator);
        assertTrue(calculatorCaps instanceof CosinesCalculator); 
    }

    @Test
    @DisplayName("pbraford: null formula returns vincenty")
    public void testNullCalculatorGet() throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get(null);
        assertTrue(calculator instanceof VincentyCalculator);
    }

    @Test
    @DisplayName("brentj: throw BadRequestException for unknown formulas")
    public void testGetUnknownFormula() throws BadRequestException {
        Exception exception = assertThrows(BadRequestException.class, () -> {
            CalculatorFactory.get("unknown");
        });
    }

    @Test
    @DisplayName("brentj: case insensitive reading")
    public void testCaseInsensitivity() throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get("vInCenTY");
        assertTrue(calculator instanceof VincentyCalculator);
    }

    // Testing TODO's: empty string

}
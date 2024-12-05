package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestOptimizerFactory {

    @Test
    @DisplayName("brentj: return OneOptimizer for n < 1000")
    public void testGetOneOptimizer() {
        TourConstruction optimizer = OptimizerFactory.get(500, 1.0);
        assertTrue(optimizer instanceof OneOptimizer);
    }

    @Test
    @DisplayName("brentj: return NoOptimizer for n == 1000")
    public void testGetNoOptimizer() {
        TourConstruction optimizer = OptimizerFactory.get(1000, 1.0);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("brentj: return NoOptimizer for n > 1000")
    public void testGetNoOptimizerAbove100() {
        TourConstruction optimizer = OptimizerFactory.get(1500, 1.0);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("brentj: return OneOptimizer for boundary value n = 999")
    public void testGetOneOptimizerAtBoundary() {
        TourConstruction optimizer = OptimizerFactory.get(999, 1.0);
        assertTrue(optimizer instanceof OneOptimizer);
    }

    @Test
    @DisplayName("ilse2004: return NoOptimizer for negative weight")
    public void testGetNoOptimizerForNegativeWeight() {
         TourConstruction optimizer = OptimizerFactory.get(500, -1.0);
        assertTrue(optimizer instanceof NoOptimizer, "Expected NoOptimizer for negative weight");
}
    
}

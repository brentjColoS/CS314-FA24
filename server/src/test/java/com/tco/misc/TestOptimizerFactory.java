package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestOptimizerFactory {

    @Test
    @DisplayName("brentj: return OneOptimizer for n < 2000")
    public void testGetOneOptimizer() {
        TourConstruction optimizer = OptimizerFactory.get(1500, 0.1);
        assertTrue(optimizer instanceof OneOptimizer);
    }

    @Test
    @DisplayName("brentj: return NoOptimizer for n >= 2000")
    public void testGetNoOptimizer() {
        TourConstruction optimizer = OptimizerFactory.get(2000, 0.1);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("brentj: return NoOptimizer for n > 2000")
    public void testGetNoOptimizerAbove100() {
        TourConstruction optimizer = OptimizerFactory.get(2500, 0.1);
        assertTrue(optimizer instanceof NoOptimizer);
    }

    @Test
    @DisplayName("brentj: return OneOptimizer for boundary value n = 1999")
    public void testGetOneOptimizerAtBoundary() {
        TourConstruction optimizer = OptimizerFactory.get(1999, 0.1);
        assertTrue(optimizer instanceof OneOptimizer);
    }
    
}

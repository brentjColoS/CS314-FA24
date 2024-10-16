package com.tco.misc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestOptimizerFactory {

    @Test
    @DisplayName("brentj: return OneOptimizer for n < 100")
    public void testGetOneOptimizer() {
        TourConstruction optimizer = OptimizerFactory.get(50, 0.1);
        assertTrue(optimizer instanceof OneOptimizer);
    }
    
}

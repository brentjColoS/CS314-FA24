package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestNoOpt {
    @Test
    @DisplayName("ilse2004: Should do nothing")
    public void testingImprove(){
        NoOptimizer noOpt=new NoOptimizer();
        noOpt.improve();
    }

    @Test
    @DisplayName("ilse2004: Should return the original Places object")
    public void testConstruct() {
        NoOptimizer noOpt = new NoOptimizer();
        Places origPlaces = new Places();
        origPlaces.add(new Place("40.5706567", "-105.0853995"));
        Places returnPlaces = noOpt.construct(origPlaces, 6371.0, "vincenty", 1.0);
        assertNotNull(returnPlaces, "Returned Places should not be null");
        assertEquals(origPlaces.size(), returnPlaces.size(), "Returned Places should be the same number as original");
        assertEquals(origPlaces, returnPlaces, "Returned Places should be the same as original");
    }
}

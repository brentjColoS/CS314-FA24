package com.tco.misc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestNoOpt {
    @Test
    @DisplayName("ilse2004: Should do nothing")
    public void testingImprove(){
        NoOptimizer noOpt=new NoOptimizer();
        noOpt.improve();
    }
}

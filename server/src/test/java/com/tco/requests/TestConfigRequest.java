package com.tco.requests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestConfigRequest {

    private ConfigRequest conf;

    @BeforeEach
    public void createConfigurationForTestCases() {
        conf = new ConfigRequest();
        conf.buildResponse();
    }

    @Test
    @DisplayName("base: Request type is \"config\"")
    public void testType() {
        String type = conf.getRequestType();
        assertEquals("config", type);
    }

    @Test
    @DisplayName("brentj: base: Features is not null")
    public void testFeaturesNotNull(){
        assertNotNull(conf.getFeatures());
    }

    @Test
    @DisplayName("brentj: base: Formulae is not null")
    public void testFormulaeNotNull(){
        assertNotNull(conf.getFormulae());
    }

    @Test
    @DisplayName("base: Features includes \"config\"")
    public void testFeatures(){
        assertTrue(conf.validFeature("config"));
    }

    @Test
    @DisplayName("brentj: base: Features includes \"distances\"")
    public void testFeaturesDistances(){
        assertTrue(conf.validFeature("distances"));
    }

    @Test
    @DisplayName("brentj: base: Formulae includes \"vincenty\"")
    public void testFormulaeVincenty(){
        assertTrue(conf.validFormula("vincenty"));
    }

    @Test
    @DisplayName("brentj: base: Formulae includes \"haversine\"")
    public void testFormulaeHaversine(){
        assertTrue(conf.validFormula("haversine"));
    }

    @Test
    @DisplayName("brentj: base: Formulae includes \"cosines\"")
    public void testFormulaeCosine(){
        assertTrue(conf.validFormula("cosines"));
    }

    @Test
    @DisplayName("base: Team name is correct")
    public void testServerName() {
        String name = conf.getServerName();
        assertEquals("t20 Git This Bread", name);
    }
}

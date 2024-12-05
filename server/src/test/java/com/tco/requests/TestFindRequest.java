package com.tco.requests;
import com.tco.misc.Places;
import com.tco.misc.Place;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;


import com.tco.misc.BadRequestException;

public class TestFindRequest {

    private FindRequest findRequest;

    @BeforeEach
    void setUp(){
        String match="test";
        String[] type={"museum"};
        String [] where = {"USA"};
        int limit = 10;
        int found = 5;
        Places places = new Places();
        findRequest = new FindRequest(match, type, where, limit, found, places);
    }

    @Test
    @DisplayName("ilse2004: test getMatch()")
    void testingGetMatch(){
        assertEquals("test", findRequest.getMatch(), "Match should be 'test");
    }

    @Test
    @DisplayName("ilse2004: Testing  getType()")
    void testingGetType(){
        String[] type = findRequest.getType();
        assertEquals(1, type.length, "Type should contain one element");
        assertNotNull(type, "Type should not be null");
        assertEquals("museum", type[0], "type should be 'museum");
    }

    @Test
    @DisplayName("ilse2004: Test getWhere()")
    void testGetWhere(){
        String[] where = findRequest.getWhere();
        assertEquals(1, where.length, "where should contain one");
        assertEquals("USA", where[0], "where should be 'USA'");
        assertNotNull(where, "where should not be null");;
    }

    @Test
    @DisplayName("trowbsco: testing getLimit()")
    void testGetLimit(){
        assertEquals(10, findRequest.getLimit());
    }

    @Test 
    @DisplayName("trowbsco: testing getFound()")
    void testGetFound(){
        assertEquals(5, findRequest.getFound());
    }

    @Test
    @DisplayName("brentj: Testing getPlaces()")
    void testGetPlaces(){
        Places places = findRequest.getPlaces();
        assertNotNull(places, "Places should not be null");
    }

    @Test
    @DisplayName("brentj: Testing with null type and where")
    void testNullTypeAndWhere() {
        String match = "test";
        String[] type = null;
        String[] where = null;
        int limit = 10;
        int found = 5;
        Places places = new Places();

        FindRequest nullRequest = new FindRequest(match, type, where, limit, found, places);
        assertNotNull(nullRequest, "FindRequest should be created successfully with null type and where");
    }

    @Test
    @DisplayName("brentj: Testing empty match")
    void testEmptyMatch() {
        String match = "";
        String[] type = {"park"};
        String[] where = {"Canada"};
        int limit = 5;
        int found = 0;
        Places places = new Places();

        FindRequest emptyMatchRequest = new FindRequest(match, type, where, limit, found, places);
        assertEquals("", emptyMatchRequest.getMatch(), "Match should be an empty string");
        assertEquals(0, emptyMatchRequest.getFound(), "Found should be 0 for empty match");
    }

    @Test
    @DisplayName("brentj: Testing large limit")
    void testLargeLimit() {
        String match = "test";
        String[] type = {"landmark"};
        String[] where = {"Europe"};
        int limit = 1000;
        int found = 500;
        Places places = new Places();

        FindRequest largeLimitRequest = new FindRequest(match, type, where, limit, found, places);
        assertEquals(1000, largeLimitRequest.getLimit(), "Limit should be 1000");
        assertEquals(500, largeLimitRequest.getFound(), "Found should match the given value");
    }

}

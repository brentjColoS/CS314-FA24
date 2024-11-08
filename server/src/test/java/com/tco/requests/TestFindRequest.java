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

}

package com.tco.misc;

public class Select {

    private final static String TABLE = "world";
	private final static String COLUMNS = "world.id,world.name,latitude,longitude,altitude,type,world.municipality,region.name as region,country.name as country";
    private final static String COLUMN = "name";

    static String near(int limit, double latitude, double latitudeDelta, double longitude, double longitudeDelta) {
        // international date line wrapping at 180,-180
        String where =  String.format(" WHERE latitude BETWEEN %f AND %f AND longitude BETWEEN %f AND %f", latitude, latitudeDelta, longitude, longitudeDelta);
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    // Updated match to form where string for match query 
    static String match(String match, int limit) {
        String where = " WHERE world.name LIKE \"%" + match + "%\""
                        + " OR region.name LIKE \"%" + match + "%\""
                        + " OR world.municipality LIKE \"%" + match + "%\""
                        + " OR country.name LIKE \"%" + match + "%\""
                        + " OR continent.name LIKE \"%" + match + "%\""
                        + " OR world.ID LIKE \"%" + match + "%\"";
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    // Statement for near
    static String statement(String where, String data, String limit) {
        return "SELECT "
              + data
              + " FROM " + TABLE
              + " INNER JOIN continent ON world.continent = continent.id"
              + " INNER JOIN country ON world.iso_country = country.id"
              + " INNER JOIN region ON world.iso_region = region.id"
              + where
              + " ORDER BY world.id, continent.name, latitude, longitude, altitude, type, world.municipality, region.name, country.name;";
    }
}
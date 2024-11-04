package com.tco.misc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import com.tco.misc.Place;
import com.tco.misc.Places;

public class Database {

    private final static String TABLE = "world";
	private final static String COLUMNS = "id,name,municipality,iso_region,iso_country,continent,latitude,longitude,altitude";


    public static ResultSet performQuery (String sql) throws Exception {
        try (
              // connect to the database and query
              Connection conn = DriverManager.getConnection(Credential.url(), Credential.USER,
                    Credential.PASSWORD);
              Statement query = conn.createStatement();
        ) {
            ResultSet results = query.executeQuery(sql);
            return results;
        } catch (Exception e) {
            throw e;
        }
    }

    public static Integer found(String sql) throws Exception {
        ResultSet results = performQuery(sql);
        if (!results.next()) {
            throw new Exception("No count results in found query.");
        }
        return results.getInt("count");
    }


    public static Places places(String sql) throws Exception {
        ResultSet results = performQuery(sql);
        String columns = COLUMNS;
        int count = 0;
        String[] cols = columns.split(",");
        Places places = new Places();
        while (results.next()) {
            Place place = new Place();
            for (String col : cols) {
                place.put(col, results.getString(col));
            }
            place.put("index", String.format("%d", ++count));
            places.add(place);
        }
        return places;
    }
}
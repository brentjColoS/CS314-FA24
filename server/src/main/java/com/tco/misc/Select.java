public class Select {

    private final static String TABLE = "world";
	private final static String COLUMNS = "id,name,municipality,iso_region,iso_country,continent,latitude,longitude,altitude";
    private final static String COLUMN = "name";

    static String near(int limit, double latitude, double latitudeDelta, double longitude, double longitudeDelta) {
        // international date line wrapping at 180,-180
        String where =  String.format(" WHERE latitude BETWEEN %f AND %f AND longitude BETWEEN %f AND %f", latitude, latitudeDelta, longitude, longitudeDelta);
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    static String found(String match) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, "COUNT(*) AS count ", "");
    }

    static String match(String match, int limit) {
        String where = " WHERE " + COLUMN + " LIKE \"%" + match + "%\" ";
        return statement(where, COLUMNS + " ", "LIMIT " + limit);
    }

    static String statement(String where, String data, String limit) {
        return "SELECT "
              + data
              + " FROM " + TABLE
              + where
              + limit
              + " ;";
    }
}
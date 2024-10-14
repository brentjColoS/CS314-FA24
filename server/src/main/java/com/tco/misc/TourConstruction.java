package com.tco.misc;
import com.tco.misc.BadRequestException;

public abstract class TourConstruction {

    /*
    implements nearest neighbor and returns reordered Places starting from first place
    this implementation can be changed to run for every possible starting place and find which
    final route is shortest
    */
    public Places construct (Places places, double radius, String formula, double response) throws BadRequestException{
        // initialize proper calculator
        DistanceCalculator calculator = CalculatorFactory.get(formula);
        // initialize placesCount, Place[] placesArray from Places, boolean[] of visited indices,
        // route for final Places
        int placesCount = places.size();
        Place[] placesArray = new Place[placesCount];
        placesArray = places.toArray(placesArray);
        boolean[] visited = new boolean[placesCount];
        Places route = new Places();
        // set current Place, mark visited, add to final route
        Place current = placesArray[0];
        visited[0] = true;
        route.add(current);
        // loop through total amount of places
        /* for (int i = 1; i < placesCount; i++) {
            int nearestIndex = -1;
            long nearestDist = Long.MAX_VALUE;
            // loop through each place not in visited to find nearest neighbor
            for (int j = 0; j < placesCount; j++) {
                if (!visited[j]) {
                    long currDist = calculator.between(current, placesArray[j], radius);
                    if (currDist < nearestDist) {
                        nearestIndex = j;
                        nearestDist = currDist;
                    }
                }
            }
            // add nearest neighbor to final route, visited, and set as new current
            route.add(placesArray[nearestIndex]);
            visited[nearestIndex] = true;
            current = placesArray[nearestIndex];
        } */
        return loopThroughPlaces(calculator, route, placesArray, placesCount, current, visited, radius);
    }

    public void improve() {}

    public Places loopThroughPlaces(DistanceCalculator calculator, Places route, Place[] placesArray, int placesCount, Place current, boolean[] visited, double radius) {
        for (int i = 1; i < placesCount; i++) {
            int nearestIndex = -1;
            long nearestDist = Long.MAX_VALUE;
            // loop through each place not in visited to find nearest neighbor
            for (int j = 0; j < placesCount; j++) {
                if (!visited[j]) {
                    long currDist = calculator.between(current, placesArray[j], radius);
                    if (currDist < nearestDist) {
                        nearestIndex = j;
                        nearestDist = currDist;
                    }
                }
            }
            // add nearest neighbor to final route, visited, and set as new current
            route.add(placesArray[nearestIndex]);
            visited[nearestIndex] = true;
            current = placesArray[nearestIndex];
        }
        return route;
    }

    

}
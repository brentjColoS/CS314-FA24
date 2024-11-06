package com.tco.misc;
import com.tco.misc.BadRequestException;

public abstract class TourConstruction {

    /*
    implements nearest neighbor and returns reordered Places starting from first place
    this implementation can be changed to run for every possible starting place and find which
    final route is shortest
    */
    public Places construct(Places places, double radius, String formula, double response) throws BadRequestException {
        DistanceCalculator calculator = CalculatorFactory.get(formula);
        int placesCount = places.size();
        Place[] placesArray = places.toArray(new Place[placesCount]);
        boolean[] visited = new boolean[placesCount];
        
        // start route and set starting place
        Places route = initializeRoute(placesArray, visited);
        Place current = route.get(0);
    
        // nearest neighbor loop
        for (int i = 1; i < placesCount; i++) {
            int nearestIndex = findNearestNeighbor(current, placesArray, visited, calculator, radius);
            route.add(placesArray[nearestIndex]);
            visited[nearestIndex] = true;
            current = placesArray[nearestIndex];
        }
        
        return route;
    }
    
    // separated method to create initial route with designated starting place
    private Places initializeRoute(Place[] placesArray, boolean[] visited) {
        Places route = new Places();
        route.add(placesArray[0]);
        visited[0] = true;
        return route;
    }
    
    // separated nearest neighbor method
    private int findNearestNeighbor(Place current, Place[] placesArray, boolean[] visited, DistanceCalculator calculator, double radius) {
        int nearestIndex = -1;
        long nearestDist = Long.MAX_VALUE;
    
        for (int j = 0; j < placesArray.length; j++) {
            if (!visited[j]) {
                long currDist = calculator.between(current, placesArray[j], radius);
                if (currDist < nearestDist) {
                    nearestIndex = j;
                    nearestDist = currDist;
                }
            }
        }
        
        return nearestIndex;
    }
    

    public void improve() {}

}
package com.tco.misc;
import com.tco.misc.BadRequestException;

public abstract class TourConstruction {
    //In order to shorten parameter length, made a lot of those parameters instance variables. 
    private DistanceCalculator calculator;
    private Place[] placesArray;
    private boolean[] visited;
    private double radius; 
    /*
    implements nearest neighbor and returns reordered Places starting from first place
    this implementation can be changed to run for every possible starting place and find which
    final route is shortest
    */
    public Places construct(Places places, double radius, String formula, double response) throws BadRequestException {
        int placesCount = places.size();
        this.calculator = CalculatorFactory.get(formula);
        this.placesArray = places.toArray(new Place[placesCount]);
        this.visited = new boolean[placesCount];
        this.radius = radius;

        // start route and set starting place
        Places route = initializeRoute();
        Place current = route.get(0);
    
        // nearest neighbor loop
        for (int i = 1; i < placesCount; i++) {
            int nearestIndex = findNearestNeighbor(current);
            route.add(placesArray[nearestIndex]);
            visited[nearestIndex] = true;
            current = placesArray[nearestIndex];
        }
        
        return route;
    }
    
    // separated method to create initial route with designated starting place
    private Places initializeRoute() {
        Places route = new Places();
        route.add(placesArray[0]);
        visited[0] = true;
        return route;
    }
    
    // separated nearest neighbor method
    private int findNearestNeighbor(Place current) {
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
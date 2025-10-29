////package com.tsp.tsp_genetic.algorithm;
////
////public class Population {
////
////}
//
//
//package com.tsp.tsp_genetic.algorithm;
//
//import com.tsp.tsp_genetic.model.City;
//import com.tsp.tsp_genetic.model.Route;
//import java.util.ArrayList;
//import java.util.Comparator;
//import java.util.List;
//
//public class Population {
//    private List<Route> routes;
//
//    public Population(List<City> cities, int size) {
//        routes = new ArrayList<>();
//        for (int i = 0; i < size; i++) {
//            List<City> shuffled = new ArrayList<>(cities);
//            Route route = new Route(shuffled);
//            route.shuffle();
//            routes.add(route);
//        }
//    }
//
//    public List<Route> getRoutes() {
//        return routes;
//    }
//
//    public Route getFittest() {
//        return routes.stream()
//                .min(Comparator.comparingDouble(Route::getDistance))
//                .orElse(null);
//    }
//}
//


package com.tsp.tsp_genetic.algorithm;

import com.tsp.tsp_genetic.model.City;
import com.tsp.tsp_genetic.model.Route;
import java.util.*;

public class Population {
    private List<Route> routes;

    public Population(List<City> cities, int populationSize) {
        routes = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            routes.add(new Route(cities));
        }
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public Route getFittest() {
        return routes.stream()
                .min(Comparator.comparingDouble(Route::getDistance))
                .orElse(null);
    }
}

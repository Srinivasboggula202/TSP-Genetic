////package com.tsp.tsp_genetic.model;
////
////public class Route {
////
////}
//
//
//package com.tsp.tsp_genetic.model;
//
//import lombok.Data;
//import java.util.Collections;
//import java.util.List;
//
//@Data
//public class Route {
//    private List<City> cities;
//    private double distance;
//
//    public Route(List<City> cities) {
//        this.cities = cities;
//        calculateTotalDistance();
//    }
//
//    public void calculateTotalDistance() {
//        double total = 0;
//        for (int i = 0; i < cities.size(); i++) {
//            City from = cities.get(i);
//            City to = cities.get((i + 1) % cities.size());
//            total += from.distanceTo(to);
//        }
//        this.distance = total;
//    }
//
//    public void shuffle() {
//        Collections.shuffle(cities);
//        calculateTotalDistance();
//    }
//}

//package com.tsp.tsp_genetic.model;
//
//import java.util.*;
//
//public class Route {
//    private List<City> cities;
//    private double distance = 0;
//
//    public Route(List<City> cities) {
//        this.cities = new ArrayList<>(cities);
//        Collections.shuffle(this.cities);
//    }
//
//    public Route(List<City> cities, boolean shuffle) {
//        this.cities = new ArrayList<>(cities);
//        if (shuffle) Collections.shuffle(this.cities);
//    }
//
//    public List<City> getCities() {
//        return cities;
//    }
//
//    public double getDistance() {
//        if (distance == 0) {
//            double total = 0;
//            for (int i = 0; i < cities.size() - 1; i++) {
//                total += cities.get(i).distanceTo(cities.get(i + 1));
//            }
//            total += cities.get(cities.size() - 1).distanceTo(cities.get(0)); // return to start
//            distance = total;
//        }
//        return distance;
//    }
//
//    public Route copy() {
//        Route copy = new Route(this.cities, false);
//        copy.distance = this.distance;
//        return copy;
//    }
//}


package com.tsp.tsp_genetic.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Route {
    private List<City> cities = new ArrayList<>();
    private double distance = 0;
    private List<Integer> order = new ArrayList<>();

    public Route() {}
    public Route(List<City> cities) {
        this.cities = new ArrayList<>(cities);
        Collections.shuffle(this.cities);
        calculateTotalDistance();
    }

    public void calculateTotalDistance() {
        double total = 0;
        for (int i = 0; i < cities.size(); i++) {
            int next = (i + 1) % cities.size();
            total += cities.get(i).distanceTo(cities.get(next));
        }
        this.distance = total;
        this.order.clear();
        for (int i = 0; i < cities.size(); i++) {
            this.order.add(i + 1);
        }
    }

    public List<City> getCities() { return cities; }
    public double getDistance() { return distance; }
    public List<Integer> getOrder() { return order; }
}

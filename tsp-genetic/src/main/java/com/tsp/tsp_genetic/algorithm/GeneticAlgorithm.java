////package com.tsp.tsp_genetic.algorithm;
////
////public class GeneticAlgorithm {
////
////}
//
//package com.tsp.tsp_genetic.algorithm;
//
//import com.tsp.tsp_genetic.model.City;
//import com.tsp.tsp_genetic.model.Route;
//import java.util.*;
//
//public class GeneticAlgorithm {
//    private double mutationRate;
//    private int elitismCount;
//
//    public GeneticAlgorithm(double mutationRate, int elitismCount) {
//        this.mutationRate = mutationRate;
//        this.elitismCount = elitismCount;
//    }
//
//    public Population evolve(Population population) {
//        List<Route> newRoutes = new ArrayList<>();
//
//        // Elitism - keep the best route
//        newRoutes.add(population.getFittest());
//
//        while (newRoutes.size() < population.getRoutes().size()) {
//            Route parent1 = selectParent(population);
//            Route parent2 = selectParent(population);
//            Route child = crossover(parent1, parent2);
//            mutate(child);
//            newRoutes.add(child);
//        }
//
//        return new PopulationFromRoutes(newRoutes);
//    }
//
//    private Route selectParent(Population population) {
//        // Tournament selection
//        List<Route> tournament = new ArrayList<>();
//        Random random = new Random();
//        for (int i = 0; i < 3; i++) {
//            tournament.add(population.getRoutes().get(random.nextInt(population.getRoutes().size())));
//        }
//        return tournament.stream().min(Comparator.comparingDouble(Route::getDistance)).get();
//    }
//
//    private Route crossover(Route parent1, Route parent2) {
//        List<City> childCities = new ArrayList<>(Collections.nCopies(parent1.getCities().size(), null));
//        Random rand = new Random();
//        int start = rand.nextInt(parent1.getCities().size());
//        int end = rand.nextInt(parent1.getCities().size());
//
//        for (int i = Math.min(start, end); i < Math.max(start, end); i++) {
//            childCities.set(i, parent1.getCities().get(i));
//        }
//
//        for (City city : parent2.getCities()) {
//            if (!childCities.contains(city)) {
//                for (int i = 0; i < childCities.size(); i++) {
//                    if (childCities.get(i) == null) {
//                        childCities.set(i, city);
//                        break;
//                    }
//                }
//            }
//        }
//
//        return new Route(childCities);
//    }
//
//    private void mutate(Route route) {
//        Random rand = new Random();
//        List<City> cities = route.getCities();
//        for (int i = 0; i < cities.size(); i++) {
//            if (rand.nextDouble() < mutationRate) {
//                int j = rand.nextInt(cities.size());
//                Collections.swap(cities, i, j);
//            }
//        }
//        route.calculateTotalDistance();
//    }
//
//    // Helper for evolving
//    static class PopulationFromRoutes extends Population {
//        PopulationFromRoutes(List<Route> routes) {
//            super(routes.get(0).getCities(), routes.size());
//            this.getRoutes().clear();
//            this.getRoutes().addAll(routes);
//        }
//    }
//}


//package com.tsp.tsp_genetic.algorithm;
//
//import com.tsp.tsp_genetic.model.City;
//import com.tsp.tsp_genetic.model.Route;
//import java.util.*;
//
//public class GeneticAlgorithm {
//    private double mutationRate;
//    private int tournamentSize;
//
//    public GeneticAlgorithm(double mutationRate, int tournamentSize) {
//        this.mutationRate = mutationRate;
//        this.tournamentSize = tournamentSize;
//    }
//
//    public Population evolve(Population population) {
//        List<Route> newRoutes = new ArrayList<>();
//        for (int i = 0; i < population.getRoutes().size(); i++) {
//            Route parent1 = tournamentSelection(population);
//            Route parent2 = tournamentSelection(population);
//            Route child = crossover(parent1, parent2);
//            mutate(child);
//            newRoutes.add(child);
//        }
//        Population newPopulation = new Population(new ArrayList<>(), 0);
//        newPopulation.getRoutes().addAll(newRoutes);
//        return newPopulation;
//    }
//
//    private Route crossover(Route parent1, Route parent2) {
//        List<City> childCities = new ArrayList<>(Collections.nCopies(parent1.getCities().size(), null));
//        int start = (int) (Math.random() * parent1.getCities().size());
//        int end = (int) (Math.random() * parent1.getCities().size());
//
//        for (int i = Math.min(start, end); i < Math.max(start, end); i++) {
//            childCities.set(i, parent1.getCities().get(i));
//        }
//
//        for (City city : parent2.getCities()) {
//            if (!childCities.contains(city)) {
//                for (int i = 0; i < childCities.size(); i++) {
//                    if (childCities.get(i) == null) {
//                        childCities.set(i, city);
//                        break;
//                    }
//                }
//            }
//        }
//        return new Route(childCities, false);
//    }
//
//    private void mutate(Route route) {
//        List<City> cities = route.getCities();
//        for (int i = 0; i < cities.size(); i++) {
//            if (Math.random() < mutationRate) {
//                int j = (int) (cities.size() * Math.random());
//                Collections.swap(cities, i, j);
//            }
//        }
//    }
//
//    private Route tournamentSelection(Population population) {
//        List<Route> tournament = new ArrayList<>();
//        Random rand = new Random();
//        for (int i = 0; i < tournamentSize; i++) {
//            tournament.add(population.getRoutes().get(rand.nextInt(population.getRoutes().size())));
//        }
//        return tournament.stream()
//                .min(Comparator.comparingDouble(Route::getDistance))
//                .orElse(null);
//    }
//}
//


package com.tsp.tsp_genetic.algorithm;

import com.tsp.tsp_genetic.model.City;
import com.tsp.tsp_genetic.model.Route;
import java.util.*;

public class GeneticAlgorithm {

    private List<City> initialCities;
    private int populationSize = 100;
    private double mutationRate = 0.01;
    private int generations = 500;

    public GeneticAlgorithm(List<City> cities) {
        this.initialCities = cities;
    }

    public Route run() {
        List<Route> population = initializePopulation();

        for (int i = 0; i < generations; i++) {
            population.sort(Comparator.comparingDouble(Route::getDistance));
            List<Route> newPopulation = new ArrayList<>();

            for (int j = 0; j < populationSize / 2; j++) {
                Route parent1 = population.get(j);
                Route parent2 = population.get((j + 1) % (populationSize / 2));
                Route child = crossover(parent1, parent2);
                mutate(child);
                child.calculateTotalDistance();
                newPopulation.add(child);
            }

            population = newPopulation;
        }

        population.sort(Comparator.comparingDouble(Route::getDistance));
        return population.get(0);
    }

    private List<Route> initializePopulation() {
        List<Route> population = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            population.add(new Route(initialCities));
        }
        return population;
    }

    private Route crossover(Route p1, Route p2) {
        List<City> childCities = new ArrayList<>(p1.getCities());
        Collections.swap(childCities, 0, childCities.size() - 1);
        return new Route(childCities);
    }

    private void mutate(Route route) {
        List<City> cities = route.getCities();
        for (int i = 0; i < cities.size(); i++) {
            if (Math.random() < mutationRate) {
                int j = (int) (cities.size() * Math.random());
                Collections.swap(cities, i, j);
            }
        }
        route.calculateTotalDistance();
    }
}

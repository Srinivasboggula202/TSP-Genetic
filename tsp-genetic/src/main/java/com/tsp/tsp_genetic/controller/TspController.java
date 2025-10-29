////package com.tsp.tsp_genetic.controller;
////
////public class TspController {
////
////}
//
//
//package com.tsp.tsp_genetic.controller;
//
//import com.tsp.tsp_genetic.algorithm.GeneticAlgorithm;
//import com.tsp.tsp_genetic.algorithm.Population;
//import com.tsp.tsp_genetic.model.City;
//import com.tsp.tsp_genetic.model.Route;
//import org.springframework.web.bind.annotation.*;
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/tsp")
//@CrossOrigin(origins = "*")
//public class TspController {
//
//    @PostMapping("/solve")
//    public Map<String, Object> solveTsp(@RequestBody Map<String, Object> request) {
////        List<Map<String, Double>> cityData = (List<Map<String, Double>>) request.get("cities");
//    	List<Map<String, Object>> cityData = (List<Map<String, Object>>) request.get("cities");
//    	int populationSize = (int) request.get("populationSize");
//        int generations = (int) request.get("generations");
//        double mutationRate = ((Number) request.get("mutationRate")).doubleValue();
//
//        List<City> cities = new ArrayList<>();
//        int id = 0;
////        for (Map<String, Double> city : cityData) {
////            cities.add(new City(id++, city.get("x"), city.get("y")));
////        }
//        
//        for (Map<String, Object> city : cityData) {
//            double x = ((Number) city.get("x")).doubleValue();
//            double y = ((Number) city.get("y")).doubleValue();
//            cities.add(new City(id++, x, y));
//        }
//
//        
//        Population population = new Population(cities, populationSize);
//        GeneticAlgorithm ga = new GeneticAlgorithm(mutationRate, 1);
//
//        Route best = population.getFittest();
//
//        for (int gen = 0; gen < generations; gen++) {
//            population = ga.evolve(population);
//            Route currentBest = population.getFittest();
//            if (currentBest.getDistance() < best.getDistance()) {
//                best = currentBest;
//            }
//        }
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("bestRoute", best.getCities());
//        response.put("distance", best.getDistance());
//        return response;
//    }
//}

//package com.tsp.tsp_genetic.controller;
//
//import com.tsp.tsp_genetic.algorithm.GeneticAlgorithm;
//import com.tsp.tsp_genetic.algorithm.Population;
//import com.tsp.tsp_genetic.model.City;
//import com.tsp.tsp_genetic.model.Route;
//import org.springframework.web.bind.annotation.*;
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/tsp")
//@CrossOrigin(origins = "*")
//public class TspController {
//
//    @PostMapping("/solve")
//    public Map<String, Object> solveTsp(@RequestBody Map<String, Object> request) {
//        List<Map<String, Double>> cityData = (List<Map<String, Double>>) request.get("cities");
//        int populationSize = (int) request.get("populationSize");
//        int generations = (int) request.get("generations");
//        double mutationRate = ((Number) request.get("mutationRate")).doubleValue();
//
//        List<City> cities = new ArrayList<>();
//        int id = 0;
//        for (Map<String, Double> city : cityData) {
//            cities.add(new City(id++, city.get("x"), city.get("y")));
//        }
//
//        Population population = new Population(cities, populationSize);
//        GeneticAlgorithm ga = new GeneticAlgorithm(mutationRate, 1);
//
//        Route best = population.getFittest();
//
//        for (int gen = 0; gen < generations; gen++) {
//            population = ga.evolve(population);
//            Route currentBest = population.getFittest();
//            if (currentBest.getDistance() < best.getDistance()) {
//                best = currentBest;
//            }
//        }
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("bestRoute", best.getCities());
//        response.put("distance", best.getDistance());
//        return response;
//    }
//}

package com.tsp.tsp_genetic.controller;

import com.tsp.tsp_genetic.model.City;
import com.tsp.tsp_genetic.model.Route;
import com.tsp.tsp_genetic.algorithm.GeneticAlgorithm;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tsp")
@CrossOrigin(origins = "*")
public class TspController {

    @PostMapping("/solve")
    public Route solveTSP(@RequestBody List<City> cities) {
        GeneticAlgorithm ga = new GeneticAlgorithm(cities);
        return ga.run();
    }
}

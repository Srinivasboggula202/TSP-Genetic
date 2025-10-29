////package com.tsp.tsp_genetic.model;
////
////public class City {
////
////}
//
//package com.tsp.tsp_genetic.model;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class City {
//    private int id;
//    private double x;
//    private double y;
//
//    public double distanceTo(City city) {
//        double dx = this.x - city.getX();
//        double dy = this.y - city.getY();
//        return Math.sqrt(dx * dx + dy * dy);
//    }
//}


//package com.tsp.tsp_genetic.model;
//
//public class City {
//    private int id;
//    private double x;
//    private double y;
//
//    public City(int id, double x, double y) {
//        this.id = id;
//        this.x = x;
//        this.y = y;
//    }
//
//    public int getId() { return id; }
//    public double getX() { return x; }
//    public double getY() { return y; }
//
//    public double distanceTo(City city) {
//        double dx = this.x - city.x;
//        double dy = this.y - city.y;
//        return Math.sqrt(dx * dx + dy * dy);
//    }
//
//    @Override
//    public String toString() {
//        return "City{" +
//                "id=" + id +
//                ", x=" + x +
//                ", y=" + y +
//                '}';
//    }
//}

package com.tsp.tsp_genetic.model;

public class City {
    private double x;
    private double y;

    public City() {}
    public City(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(City city) {
        double dx = this.x - city.x;
        double dy = this.y - city.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
}

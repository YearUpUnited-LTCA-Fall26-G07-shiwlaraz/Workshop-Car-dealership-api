package com.pluralsight.dealership_api.repositories;

import com.pluralsight.dealership_api.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByMakeIgnoreCase(String make);
    List<Vehicle> findByModelIgnoreCase(String model);

    List<Vehicle> findByPriceBetween(double minPrice, Double maxPrice);
    List<Vehicle> findByPriceGreaterThanEqual(double minPrice);
    List<Vehicle> findByPriceLessThanEqual(double maxPrice);

    List<Vehicle> findByYearBetween(int minYear, int maxYear);
    List<Vehicle> findByYearGreaterThanEqual(int minYear);
    List<Vehicle> findByYearLessThanEqual(int maxYear);


}

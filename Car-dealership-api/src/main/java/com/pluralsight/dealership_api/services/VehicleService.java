package com.pluralsight.dealership_api.services;


import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    public Optional<Vehicle> getVehicleByVin(Long vin) {
        return vehicleRepository.findById(vin);
    }
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }
    public Optional<Vehicle> updateVehicle(Long vin, Vehicle vehicle) {
        if (vehicleRepository.existsById(vin)) {
            vehicle.setVin(vin);
            return Optional.of(vehicleRepository.save(vehicle));
        }
        return Optional.empty();
    }
    public boolean deleteVehicle(Long vin) {
        if (vehicleRepository.existsById(vin)) {
            vehicleRepository.deleteById(vin);
            return true;
        }
        return false;
    }


    public List<Vehicle> getVehiclesByMake(String make) {
        return vehicleRepository.findByMakeIgnoreCase(make);
    }
    public List<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelIgnoreCase(model);
    }

    public List<Vehicle> getVehiclesByPrice(Double minPrice, Double maxPrice) {
        if (minPrice != null && maxPrice != null) {
            return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
        }
        if (minPrice != null) {
            return vehicleRepository.findByPriceGreaterThanEqual(minPrice);
        }
        if (maxPrice != null) {
            return vehicleRepository.findByPriceLessThanEqual(maxPrice);
        }
        return vehicleRepository.findAll();
    }
    public List<Vehicle> getVehiclesByYear(Integer minYear, Integer maxYear) {
        if (minYear != null && maxYear != null) {
            return vehicleRepository.findByYearBetween(minYear, maxYear);

        }
        if (minYear != null) {
            return vehicleRepository.findByYearGreaterThanEqual(minYear);
        }
        if (maxYear != null) {
            return vehicleRepository.findByYearLessThanEqual(maxYear);
        }
        return vehicleRepository.findAll();
    }


}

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

}

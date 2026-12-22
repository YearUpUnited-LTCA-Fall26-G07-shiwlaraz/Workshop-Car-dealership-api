package com.pluralsight.dealership_api.services;


import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }
    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

}

package com.pluralsight.dealership_api.controllers;

import com.pluralsight.dealership_api.models.Vehicle;
import com.pluralsight.dealership_api.repositories.VehicleRepository;
import com.pluralsight.dealership_api.services.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }
    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehiclesByVin (@PathVariable Long vin) {
        return vehicleService.getVehicleByVin(vin).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicleService.addVehicle(vehicle));
    }
    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long vin, @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(vin, vehicle).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long vin) {
        if (vehicleService.deleteVehicle(vin)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}

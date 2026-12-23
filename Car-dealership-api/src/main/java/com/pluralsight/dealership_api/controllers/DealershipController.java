package com.pluralsight.dealership_api.controllers;


import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.services.DealershipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {
    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }
    @GetMapping
    public ResponseEntity<List<Dealership>> getAllDealerships() {
        return ResponseEntity.ok(dealershipService.getAllDealerships());
    }
    @GetMapping("/{dealershipId}")
    public ResponseEntity<Dealership> getDealershipsById(@PathVariable Long dealershipId) {
        return dealershipService.getDealershipsById(dealershipId).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<Dealership> addDealership (@RequestBody Dealership dealership) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dealershipService.addDealership(dealership));
    }
    @PutMapping("/{dealershipId}")
    public ResponseEntity<Dealership> updateDealership(@PathVariable Long dealershipId, @RequestBody Dealership dealership) {
        return dealershipService.updateDealership(dealershipId, dealership).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{dealershipId}")
    public ResponseEntity<Void> deleteDealership(@PathVariable Long dealershipId) {
        if (dealershipService.deleteDealership(dealershipId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


}

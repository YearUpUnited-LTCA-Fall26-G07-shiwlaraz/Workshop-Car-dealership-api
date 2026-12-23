package com.pluralsight.dealership_api.services;


import com.pluralsight.dealership_api.models.Dealership;
import com.pluralsight.dealership_api.repositories.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DealershipService {
    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }
    public List<Dealership> getAllDealerships() {
        return dealershipRepository.findAll();
    }
    public Optional<Dealership> getDealershipsById(Long dealershipId) {
        return dealershipRepository.findById(dealershipId);
    }
    public Dealership addDealership(Dealership dealership) {
        return dealershipRepository.save(dealership);
    }
    public Optional<Dealership> updateDealership(Long dealershipId, Dealership dealership) {
        if (dealershipRepository.existsById(dealershipId)) {
            dealership.setDealershipId(dealershipId);
            return Optional.of(dealershipRepository.save(dealership));
        }
        return Optional.empty();
    }
    public boolean deleteDealership(Long dealershipId) {
        if (dealershipRepository.existsById(dealershipId)) {
            dealershipRepository.deleteById(dealershipId);
            return true;
        }
        return false;
    }
}

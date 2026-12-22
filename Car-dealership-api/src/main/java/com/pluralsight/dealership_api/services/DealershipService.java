package com.pluralsight.dealership_api.services;


import com.pluralsight.dealership_api.repositories.DealershipRepository;
import org.springframework.stereotype.Service;

@Service
public class DealershipService {
    private final DealershipRepository dealershipRepository;

    public DealershipService(DealershipRepository dealershipRepository) {
        this.dealershipRepository = dealershipRepository;
    }
}

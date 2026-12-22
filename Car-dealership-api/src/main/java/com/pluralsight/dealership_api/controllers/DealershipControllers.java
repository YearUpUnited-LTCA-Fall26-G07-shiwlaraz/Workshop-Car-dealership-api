package com.pluralsight.dealership_api.controllers;


import com.pluralsight.dealership_api.repositories.DealershipRepository;
import com.pluralsight.dealership_api.services.DealershipService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipControllers {
    public final DealershipService dealershipService;

    public DealershipControllers(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }
}

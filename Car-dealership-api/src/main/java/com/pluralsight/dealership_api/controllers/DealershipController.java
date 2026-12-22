package com.pluralsight.dealership_api.controllers;


import com.pluralsight.dealership_api.services.DealershipService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {
    public final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }
}

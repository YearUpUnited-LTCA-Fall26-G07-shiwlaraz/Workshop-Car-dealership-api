package com.pluralsight.dealership_api.repositories;

import com.pluralsight.dealership_api.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Long> {
}

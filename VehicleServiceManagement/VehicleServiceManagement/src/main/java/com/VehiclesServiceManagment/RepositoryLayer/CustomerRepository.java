package com.VehiclesServiceManagment.RepositoryLayer;

import org.springframework.data.jpa.repository.JpaRepository;
import com.VehiclesServiceManagment.EntityLayer.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}


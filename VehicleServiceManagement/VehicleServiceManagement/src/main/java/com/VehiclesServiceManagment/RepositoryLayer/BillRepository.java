package com.VehiclesServiceManagment.RepositoryLayer;


import com.VehiclesServiceManagment.EntityLayer.Bill;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BillRepository extends JpaRepository<Bill, Integer> {
}

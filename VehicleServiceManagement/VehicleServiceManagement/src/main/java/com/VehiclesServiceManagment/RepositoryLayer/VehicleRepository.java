package com.VehiclesServiceManagment.RepositoryLayer;


import org.springframework.data.jpa.repository.JpaRepository;
import com.VehiclesServiceManagment.EntityLayer.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
}


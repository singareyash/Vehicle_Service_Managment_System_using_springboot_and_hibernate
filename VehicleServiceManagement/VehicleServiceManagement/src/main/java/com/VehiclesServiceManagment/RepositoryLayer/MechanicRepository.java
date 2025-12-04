package com.VehiclesServiceManagment.RepositoryLayer;

import org.springframework.data.jpa.repository.JpaRepository;
import com.VehiclesServiceManagment.EntityLayer.Mechanic;

public interface MechanicRepository extends JpaRepository<Mechanic, Integer> {
}


package com.VehiclesServiceManagment.RepositoryLayer;


import org.springframework.data.jpa.repository.JpaRepository;
import com.VehiclesServiceManagment.EntityLayer.ServiceRequest;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Integer> {
}

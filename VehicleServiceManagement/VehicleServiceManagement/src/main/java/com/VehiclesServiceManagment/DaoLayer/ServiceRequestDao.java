package com.VehiclesServiceManagment.DaoLayer;

import com.VehiclesServiceManagment.EntityLayer.ServiceRequest;
import com.VehiclesServiceManagment.RepositoryLayer.ServiceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ServiceRequestDao {

    @Autowired
    private ServiceRequestRepository serviceRequestRepository;

    public ServiceRequest saveServiceRequest(ServiceRequest serviceRequest) {
        return serviceRequestRepository.save(serviceRequest);
    }

    public Optional<ServiceRequest> findById(int id) {
        return serviceRequestRepository.findById(id);
    }

    public List<ServiceRequest> findAll() {
        return serviceRequestRepository.findAll();
    }

    public void deleteById(int id) {
        serviceRequestRepository.deleteById(id);
    }
}


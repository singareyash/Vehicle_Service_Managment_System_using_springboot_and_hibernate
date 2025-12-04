package com.VehiclesServiceManagment.ServiceLayer;

import com.VehiclesServiceManagment.DaoLayer.ServiceRequestDao;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.ServiceRequest;
import com.VehiclesServiceManagment.ExceptionLayer.IDNotFoundException;
import com.VehiclesServiceManagment.ExceptionLayer.NORecordFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceRequestService {

    @Autowired
    private ServiceRequestDao serviceRequestDao;


    public ResponseEntity<ResponseStructure<ServiceRequest>> saveServiceRequest(ServiceRequest serviceRequest) {
        ResponseStructure<ServiceRequest> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Service Request saved successfully");
        response.setData(serviceRequestDao.saveServiceRequest(serviceRequest));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    public ResponseEntity<ResponseStructure<ServiceRequest>> updateServiceRequest(ServiceRequest serviceRequest) {
        Optional<ServiceRequest> optional = serviceRequestDao.findById(serviceRequest.getId());
        if (optional.isPresent()) {
            ResponseStructure<ServiceRequest> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Service Request updated successfully");
            response.setData(serviceRequestDao.saveServiceRequest(serviceRequest));
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Service Request ID not found: " + serviceRequest.getId());
    }


    public ResponseEntity<ResponseStructure<ServiceRequest>> getServiceRequestById(int id) {
        Optional<ServiceRequest> optional = serviceRequestDao.findById(id);
        if (optional.isPresent()) {
            ResponseStructure<ServiceRequest> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Service Request found successfully");
            response.setData(optional.get());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Service Request ID not found: " + id);
    }


    public ResponseEntity<ResponseStructure<List<ServiceRequest>>> getAllServiceRequests() {
        List<ServiceRequest> requests = serviceRequestDao.findAll();
        ResponseStructure<List<ServiceRequest>> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("All Service Requests retrieved successfully");
        response.setData(requests);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    public ResponseEntity<ResponseStructure<String>> deleteServiceRequest(int id) {
        Optional<ServiceRequest> optional = serviceRequestDao.findById(id);
        if (optional.isPresent()) {
            serviceRequestDao.deleteById(id);
            ResponseStructure<String> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Service Request deleted successfully");
            response.setData("Deleted ID: " + id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new NORecordFoundException("Service Request record not found: " + id);
    }
}


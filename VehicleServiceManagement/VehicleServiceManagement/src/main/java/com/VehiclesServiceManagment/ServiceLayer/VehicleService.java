
package com.VehiclesServiceManagment.ServiceLayer;

import com.VehiclesServiceManagment.DaoLayer.VehicleDao;
import com.VehiclesServiceManagment.DaoLayer.CustomerDao;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.Customer;
import com.VehiclesServiceManagment.EntityLayer.Vehicle;
import com.VehiclesServiceManagment.ExceptionLayer.IDNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    private VehicleDao vehicleDao;

    @Autowired
    private CustomerDao customerDao; // Added to link customer

    // Save vehicle & link with customer
    public ResponseEntity<ResponseStructure<Vehicle>> saveVehicle(Vehicle vehicle, int customerId) {
        Optional<Customer> optionalCustomer = customerDao.findById(customerId);
        if (optionalCustomer.isPresent()) {
            Customer customer = optionalCustomer.get();
            vehicle.setCustomer(customer); // link customer before saving

            Vehicle savedVehicle = vehicleDao.saveVehicle(vehicle);

            ResponseStructure<Vehicle> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.CREATED.value());
            response.setMessage("Vehicle saved successfully and linked with Customer ID: " + customerId);
            response.setData(savedVehicle);

            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        throw new IDNotFoundException("Customer ID not found: " + customerId);
    }

    public ResponseEntity<ResponseStructure<Vehicle>> updateVehicle(Vehicle vehicle) {
        Optional<Vehicle> optionalVehicle = vehicleDao.findById(vehicle.getId());
        if (optionalVehicle.isPresent()) {
            Vehicle updatedVehicle = vehicleDao.saveVehicle(vehicle);

            ResponseStructure<Vehicle> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Vehicle updated successfully");
            response.setData(updatedVehicle);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Vehicle ID not found: " + vehicle.getId());
    }

    public ResponseEntity<ResponseStructure<List<Vehicle>>> getAllVehicles() {
        List<Vehicle> vehicles = vehicleDao.findAllVehicles();

        ResponseStructure<List<Vehicle>> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("All vehicles retrieved successfully");
        response.setData(vehicles);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Vehicle>> getVehicleById(int id) {
        Optional<Vehicle> optionalVehicle = vehicleDao.findById(id);
        if (optionalVehicle.isPresent()) {
            ResponseStructure<Vehicle> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Vehicle found successfully");
            response.setData(optionalVehicle.get());

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Vehicle ID not found: " + id);
    }

    public ResponseEntity<ResponseStructure<String>> deleteVehicle(int id) {
        Optional<Vehicle> optionalVehicle = vehicleDao.findById(id);
        if (optionalVehicle.isPresent()) {
            vehicleDao.deleteVehicle(id);

            ResponseStructure<String> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Vehicle deleted successfully");
            response.setData("Deleted Vehicle ID: " + id);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Vehicle ID not found: " + id);
    }
}


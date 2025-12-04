package com.VehiclesServiceManagment.ServiceLayer;

import com.VehiclesServiceManagment.DaoLayer.CustomerDao;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.Customer;
import com.VehiclesServiceManagment.ExceptionLayer.IDNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerDao customerDao;

    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(Customer customer) {
        ResponseStructure<Customer> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Customer saved successfully");
        response.setData(customerDao.saveCustomer(customer));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(Customer customer) {
        Optional<Customer> opt = customerDao.findById(customer.getId());
        if (opt.isPresent()) {
            ResponseStructure<Customer> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Customer updated successfully");
            response.setData(customerDao.updateCustomer(customer));
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Customer ID not found: " + customer.getId());
    }

    public ResponseEntity<ResponseStructure<Customer>> getCustomerById(int id) {
        Optional<Customer> opt = customerDao.findById(id);
        if (opt.isPresent()) {
            ResponseStructure<Customer> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Customer fetched successfully");
            response.setData(opt.get());
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Customer ID not found: " + id);
    }

    public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers() {
        List<Customer> customers = customerDao.findAllCustomers();
        ResponseStructure<List<Customer>> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("All customers fetched successfully");
        response.setData(customers);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<String>> deleteCustomer(int id) {
        Optional<Customer> opt = customerDao.findById(id);
        if (opt.isPresent()) {
            customerDao.deleteCustomerById(id);
            ResponseStructure<String> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Customer deleted successfully");
            response.setData("Deleted ID: " + id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new IDNotFoundException("Customer ID not found: " + id);
    }

}

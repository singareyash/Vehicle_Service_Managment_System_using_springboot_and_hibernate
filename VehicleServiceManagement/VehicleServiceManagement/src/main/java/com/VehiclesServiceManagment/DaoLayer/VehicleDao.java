package com.VehiclesServiceManagment.DaoLayer;

import com.VehiclesServiceManagment.EntityLayer.Vehicle;
import com.VehiclesServiceManagment.RepositoryLayer.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class VehicleDao {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public Optional<Vehicle> findById(int id) {
        return vehicleRepository.findById(id);
    }

    public List<Vehicle> findAllVehicles() {
        return vehicleRepository.findAll();
    }

    public void deleteVehicle(int id) {
        vehicleRepository.deleteById(id);
    }

}

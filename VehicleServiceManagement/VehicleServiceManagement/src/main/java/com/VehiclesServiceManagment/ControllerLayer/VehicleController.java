package com.VehiclesServiceManagment.ControllerLayer;

import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.Vehicle;
import com.VehiclesServiceManagment.ServiceLayer.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    //  Save vehicle & link to customer
    @PostMapping("/save/{customerId}")
    public ResponseEntity<ResponseStructure<Vehicle>> saveVehicle(
            @RequestBody Vehicle vehicle,
            @PathVariable int customerId) {
        return vehicleService.saveVehicle(vehicle, customerId);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseStructure<Vehicle>> updateVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(vehicle);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Vehicle>> getVehicleById(@PathVariable int id) {
        return vehicleService.getVehicleById(id);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseStructure<List<Vehicle>>> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteVehicle(@PathVariable int id) {
        return vehicleService.deleteVehicle(id);
    }
}

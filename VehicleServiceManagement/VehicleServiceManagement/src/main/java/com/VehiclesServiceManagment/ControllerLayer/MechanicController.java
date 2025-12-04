package com.VehiclesServiceManagment.ControllerLayer;

import com.VehiclesServiceManagment.EntityLayer.Mechanic;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.ServiceLayer.MechanicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Mechanics")
public class MechanicController {

    @Autowired
    private MechanicService mechanicService;

    // CREATE Mechanic
    @PostMapping("/save")
    public ResponseEntity<ResponseStructure<Mechanic>> saveMechanic(@RequestBody Mechanic mechanic) {
        return mechanicService.saveMechanic(mechanic);
    }

    // GET ALL Mechanics
    @GetMapping("/all")
    public ResponseEntity<ResponseStructure<List<Mechanic>>> getAllMechanics() {
        return mechanicService.getAllMechanics();
    }

    // GET Mechanic by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Mechanic>> getMechanicById(@PathVariable int id) {
        return mechanicService.getMechanicById(id);
    }

    // UPDATE Mechanic
    @PutMapping("/update")
    public ResponseEntity<ResponseStructure<Mechanic>> updateMechanic(@RequestBody Mechanic mechanic) {
        return mechanicService.updateMechanic(mechanic);
    }

    // DELETE Mechanic by ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteMechanic(@PathVariable int id) {
        return mechanicService.deleteMechanic(id);
    }
}

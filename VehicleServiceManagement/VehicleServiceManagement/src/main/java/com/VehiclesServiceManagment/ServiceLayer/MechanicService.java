package com.VehiclesServiceManagment.ServiceLayer;

import com.VehiclesServiceManagment.DaoLayer.MechanicDao;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.Mechanic;
import com.VehiclesServiceManagment.ExceptionLayer.NORecordFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MechanicService {

    @Autowired
    private MechanicDao mechanicDao;

    // CREATE Mechanic
    public ResponseEntity<ResponseStructure<Mechanic>> saveMechanic(Mechanic mechanic) {
        Mechanic savedMechanic = mechanicDao.saveMechanic(mechanic);

        ResponseStructure<Mechanic> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Mechanic saved successfully");
        response.setData(savedMechanic);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL Mechanics
    public ResponseEntity<ResponseStructure<List<Mechanic>>> getAllMechanics() {
        List<Mechanic> mechanics = mechanicDao.getAllMechanics();

        ResponseStructure<List<Mechanic>> response = new ResponseStructure<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("All mechanics retrieved successfully");
        response.setData(mechanics);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // GET Mechanic BY ID
    public ResponseEntity<ResponseStructure<Mechanic>> getMechanicById(int id) {
        Optional<Mechanic> opt = mechanicDao.findById(id);

        if (opt.isPresent()) {
            ResponseStructure<Mechanic> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Mechanic found");
            response.setData(opt.get());

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new NORecordFoundException("Mechanic ID not found: " + id);
    }

    // UPDATE Mechanic
    public ResponseEntity<ResponseStructure<Mechanic>> updateMechanic(Mechanic mechanic) {
        Optional<Mechanic> opt = mechanicDao.findById(mechanic.getId());

        if (opt.isPresent()) {
            Mechanic updatedMechanic = mechanicDao.saveMechanic(mechanic);

            ResponseStructure<Mechanic> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Mechanic updated successfully");
            response.setData(updatedMechanic);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new NORecordFoundException("Mechanic not found with ID: " + mechanic.getId());
    }

    // DELETE Mechanic
    public ResponseEntity<ResponseStructure<String>> deleteMechanic(int id) {
        Optional<Mechanic> opt = mechanicDao.findById(id);

        if (opt.isPresent()) {
            mechanicDao.deleteMechanic(id);

            ResponseStructure<String> response = new ResponseStructure<>();
            response.setStatus(HttpStatus.OK.value());
            response.setMessage("Mechanic deleted successfully");
            response.setData("Deleted ID: " + id);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        throw new NORecordFoundException("Mechanic ID not found: " + id);
    }
}

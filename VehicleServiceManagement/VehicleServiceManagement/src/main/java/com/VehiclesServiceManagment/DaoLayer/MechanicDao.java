package com.VehiclesServiceManagment.DaoLayer;

import com.VehiclesServiceManagment.EntityLayer.Mechanic;
import com.VehiclesServiceManagment.RepositoryLayer.MechanicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MechanicDao {

    @Autowired
    private MechanicRepository mechanicRepository;


    public Mechanic saveMechanic(Mechanic mechanic) {
        return mechanicRepository.save(mechanic);
    }


    public Optional<Mechanic> findById(int id) {
        return mechanicRepository.findById(id);
    }


    public void deleteMechanic(int id) {
        mechanicRepository.deleteById(id);
    }


    public List<Mechanic> getAllMechanics() {
        return mechanicRepository.findAll();
    }
}

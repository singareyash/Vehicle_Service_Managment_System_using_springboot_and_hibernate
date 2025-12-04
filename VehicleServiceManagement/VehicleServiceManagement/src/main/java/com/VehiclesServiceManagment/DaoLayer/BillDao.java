package com.VehiclesServiceManagment.DaoLayer;

import com.VehiclesServiceManagment.EntityLayer.Bill;
import com.VehiclesServiceManagment.RepositoryLayer.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BillDao {

    @Autowired
    private BillRepository billRepository;

    public Bill saveBill(Bill bill)
    {
       return billRepository.save(bill);
    }

    public Bill UpdateBill(Bill bill)
    {
        return billRepository.save(bill);
    }

    public Optional<Bill> findbyid(Integer id)
    {
        return billRepository.findById(id);
    }

    public void deleteBillById(int id) {
        billRepository.deleteById(id);
    }

    public List<Bill> findAllBills()
    {
        return billRepository.findAll();
    }


}

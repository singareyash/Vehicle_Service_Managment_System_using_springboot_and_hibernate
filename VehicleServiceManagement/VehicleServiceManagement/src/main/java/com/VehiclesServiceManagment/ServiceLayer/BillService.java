package com.VehiclesServiceManagment.ServiceLayer;


import com.VehiclesServiceManagment.DaoLayer.BillDao;
import com.VehiclesServiceManagment.DtoLayer.ResponseStructure;
import com.VehiclesServiceManagment.EntityLayer.Bill;
import com.VehiclesServiceManagment.ExceptionLayer.IDNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BillService {

    @Autowired
    private BillDao billDao;

    public ResponseEntity<ResponseStructure<String>> savedBills(Bill bill) {
        ResponseStructure respone = new ResponseStructure();
        respone.setStatus(HttpStatus.OK.value());
        respone.setMessage("Saved Bill Sucuesfullly");
        respone.setData(billDao.saveBill(bill));
        return new ResponseEntity<>(respone, HttpStatus.CREATED);
    }

    public ResponseEntity<ResponseStructure<String>> UpdateBills(Bill bill) {
        Optional<Bill> opts = billDao.findbyid(bill.getId());
        if (!opts.isEmpty()) {
            ResponseStructure response = new ResponseStructure();
            response.setMessage("Updated sucuesfully here");
            response.setData(billDao.UpdateBill(bill));
            response.setStatus(HttpStatus.OK.value());
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        throw new IDNotFoundException("Id not found here invalid it is ");
    }

}

package com.VehiclesServiceManagment.EntityLayer;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double totalAmount = 0.0;
    private String paymentStatus = "Unpaid"; // default value
    private String paymentMode = "Not Selected"; // default value

    @OneToOne(mappedBy = "bill")
    private ServiceRequest serviceRequest;
}

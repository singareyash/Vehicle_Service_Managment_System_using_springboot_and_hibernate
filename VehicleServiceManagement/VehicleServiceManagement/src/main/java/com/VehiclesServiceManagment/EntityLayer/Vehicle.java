package com.VehiclesServiceManagment.EntityLayer;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String vehicleNumber = "";
    private String model = "";
    private String type = "";

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id")
    private Customer customer;


    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<ServiceRequest> serviceRequests = new ArrayList<>(); // no null
}



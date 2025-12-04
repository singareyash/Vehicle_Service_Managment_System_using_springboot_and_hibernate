package com.VehiclesServiceManagment.EntityLayer;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Entity
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Mechanic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String expertise;

    private String contact = "";  //  prevents null, empty by default

    @OneToMany(mappedBy = "mechanic", cascade = CascadeType.ALL)
    private List<ServiceRequest> serviceRequests = new ArrayList<>();  //  avoids null
}

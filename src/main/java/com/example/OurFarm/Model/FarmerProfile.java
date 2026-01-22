package com.example.OurFarm.Model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class FarmerProfile {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String farmerName;

    @Column
    private double latitude;

    @Column
    private double logitude;

    @Column
    private boolean verifide;



}

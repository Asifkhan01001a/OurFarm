package com.example.OurFarm.Model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Address {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private double lotitude;

    @Column(nullable = false)
    private double langitude;

    @Column
    private String addressLine;

    @Column
    private String city;

    @Column
    private String state;

    @Column
    private int pin;

    @Column
    private boolean isItDefault;




}

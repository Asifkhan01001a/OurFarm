package com.example.OurFarm.Model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class Payment {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String transactionRef;

}

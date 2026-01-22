package com.example.OurFarm.Model;

import com.example.OurFarm.Utility.Enums.Role;
import jakarta.persistence.*;

public class User {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column(length = 10)
    private int phoneNo;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Column
    private boolean active;

}

package com.example.OurFarm.Model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
public class FarmerProduct {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private long quantity;

}

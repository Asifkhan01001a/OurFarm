package com.example.OurFarm.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductQuality {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String grade;

    @Column
    private int price;

}

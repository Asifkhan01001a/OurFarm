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
public class Reviwe {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column()
    private int rating;

    @Column
    private String comment;
}

package com.example.OurFarm.Model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrderEntity {

    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column
    private double totalAmount;

    @CreationTimestamp
    Date createdAt;



}

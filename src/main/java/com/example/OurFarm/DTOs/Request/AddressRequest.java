package com.example.OurFarm.DTOs.Request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class AddressRequest {

    private double latitude;
    private double longitude;
    private String city;
    private int pin;
    private boolean isItDefault;

}

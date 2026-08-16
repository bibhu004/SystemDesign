package com.ride.ride.booking.model;

import com.ride.ride.booking.enums.VehicleType;

import lombok.Data;

@Data
public class Vehicle {


    private String vehicleNumber;
    private VehicleType vehicleType;
}

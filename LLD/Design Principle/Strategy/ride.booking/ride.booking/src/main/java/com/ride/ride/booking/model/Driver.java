package com.ride.ride.booking.model;

import com.ride.ride.booking.enums.DriverStatus;

import lombok.Data;

@Data
public class Driver {

    private User user;
    private DriverStatus status;
    private Vehicle vehicle;
}

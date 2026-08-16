package com.ride.ride.booking.model;

import java.time.LocalDateTime;

import com.ride.ride.booking.enums.RideStatus;
import com.ride.ride.booking.enums.VehicleType;

import lombok.Data;

@Data
public class Ride {

    private Long id;
    private Passenger passenger;
    private Driver Driver;
    private Location pickupLocation;
    private Location dropLocation;
    private VehicleType vehicleType;
    private RideStatus rideStatus;
    private double distance;
    private double fare;
    private LocalDateTime requestedAt;
}

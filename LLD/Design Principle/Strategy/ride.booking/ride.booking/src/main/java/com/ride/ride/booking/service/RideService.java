package com.ride.ride.booking.service;

import java.lang.reflect.AccessFlag.Location;
import java.sql.Driver;
import java.util.List;

import com.ride.ride.booking.enums.VehicleType;
import com.ride.ride.booking.interfaces.DriverMatchingService;
import com.ride.ride.booking.interfaces.PricingStrategy;
import com.ride.ride.booking.model.Passenger;
import com.ride.ride.booking.model.Ride;

public class RideService {


    private DriverMatchingService matchingService;
    private PricingStrategy pricingService;

    public Ride requestRide(
            Passenger passenger,
            Location pickup,
            Location destination,
            VehicleType vehicleType) {

        Ride ride = new Ride();

        List<Driver> drivers =
                matchingService.findDrivers(
                        pickup,
                        vehicleType
                );

        // notify candidates

        return ride;
    }

    public void startRide(String rideId) {
        // validate state
        // change REQUESTED/ASSIGNED → STARTED
    }

    public void completeRide(String rideId) {
        // validate state
        // calculate final fare
        // mark COMPLETED
    }

    public void cancelRide(String rideId) {
        // validate state
        // mark CANCELLED
    }
}

package com.ride.ride.booking.service;

import java.sql.Driver;
import java.util.ArrayList;
import java.util.List;

import com.ride.ride.booking.enums.VehicleType;
import com.ride.ride.booking.interfaces.DriverMatchingService;
import com.ride.ride.booking.model.Location;

import lombok.var;

public class NearbyDriverMatchingService implements DriverMatchingService {

    // private DriverLocationRepository locationRepository;

    @Override
    public List<Driver> findDrivers(
            Location pickup,
            VehicleType vehicleType) {

        // Find nearby drivers
        // Filter by vehicle type
        // Filter by availability
        List<Driver> drivers = new ArrayList<>();
        return drivers;
    }
}

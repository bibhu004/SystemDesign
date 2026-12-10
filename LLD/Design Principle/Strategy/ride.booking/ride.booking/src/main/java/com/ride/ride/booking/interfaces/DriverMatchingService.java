package com.ride.ride.booking.interfaces;

import java.sql.Driver;
import java.util.List;

import com.ride.ride.booking.enums.VehicleType;
import com.ride.ride.booking.model.Location;

public interface DriverMatchingService {

    List<Driver> findDrivers(
            Location pickup,
            VehicleType vehicleType);

}

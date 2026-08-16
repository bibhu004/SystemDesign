package com.ride.ride.booking.interfaces;

import java.lang.reflect.AccessFlag.Location;
import java.sql.Driver;
import java.util.List;

import com.ride.ride.booking.enums.VehicleType;

public interface DriverMatchingService {

    List<Driver> findDrivers(
            Location pickup,
            VehicleType vehicleType
    );

}

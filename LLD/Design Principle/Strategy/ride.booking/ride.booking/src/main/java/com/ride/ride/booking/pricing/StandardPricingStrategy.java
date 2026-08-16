package com.ride.ride.booking.pricing;

import com.ride.ride.booking.interfaces.PricingStrategy;
import com.ride.ride.booking.model.Ride;

public class StandardPricingStrategy implements PricingStrategy {

    @Override
    public double calculateFare(Ride ride) {

        double rate = switch (ride.getVehicleType()) {
            case MINI -> 10;
            case MICRO -> 12;
            case SUV -> 18;
        };

        return rate * ride.getDistance();
    }
}
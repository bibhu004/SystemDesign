package com.ride.ride.booking.service;

import com.ride.ride.booking.Registry.PricingRegistry;
import com.ride.ride.booking.enums.PricingType;
import com.ride.ride.booking.interfaces.PricingStrategy;
import com.ride.ride.booking.model.Ride;

public class PricingService {

    private PricingRegistry registry;

    public double calculateFare(
            Ride ride,
            PricingType pricingType) {

        PricingStrategy strategy =
                registry.getStrategy(pricingType);

        return strategy.calculateFare(ride);
    }
}

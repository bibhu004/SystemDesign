package com.ride.ride.booking.interfaces;

import com.ride.ride.booking.model.Ride;

public interface PricingStrategy {
    double calculateFare(Ride ride);
}

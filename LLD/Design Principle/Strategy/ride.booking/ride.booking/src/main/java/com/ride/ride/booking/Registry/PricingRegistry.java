package com.ride.ride.booking.Registry;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.ride.ride.booking.enums.PricingType;
import com.ride.ride.booking.interfaces.PricingStrategy;

@Component
public class PricingRegistry {

    private Map<PricingType, PricingStrategy> strategies;

    public PricingStrategy getStrategy(PricingType type) {
        return strategies.get(type);
    }
}
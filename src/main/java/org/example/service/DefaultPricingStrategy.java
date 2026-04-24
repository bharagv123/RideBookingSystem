package org.example.service;

import org.example.entity.Location;

public class DefaultPricingStrategy implements PricingStrategy {
    @Override
    public double calculateFare(Location source, Location destination) {
        double distance = Math.sqrt(
                Math.pow(source.getLatitude() - destination.getLatitude(), 2) +
                        Math.pow(source.getLongitude() - destination.getLongitude(), 2)
        );
        return distance * 100;
    }
}

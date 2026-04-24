package org.example.service;

import org.example.entity.Location;

public interface PricingStrategy {
    double calculateFare(Location source, Location destination);
}

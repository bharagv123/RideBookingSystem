package org.example.service;

import org.example.entity.Driver;
import org.example.entity.Location;
import org.example.entity.Rider;

import java.util.List;

public class NearestDriverMatchingStrategy implements DriverMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (!driver.isAvailable()) continue;

            double distance = Math.sqrt(
                    Math.pow(driver.getCurrentLocation().getLatitude() - rider.getCurrentLocation().getLatitude(), 2) +
                            Math.pow(driver.getCurrentLocation().getLongitude() - rider.getCurrentLocation().getLongitude(), 2)
            );

            if (distance < minDistance) {
                minDistance = distance;
                nearest = driver;
            }
        }
        return nearest;
    }
}

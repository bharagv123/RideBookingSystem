package org.example.service;

import org.example.entity.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RideManager {

    private final Map<String, Rider> riders;
    private final Map<String, Driver> drivers;
    private final Map<String, Ride> rides;

    private final DriverMatchingStrategy matchingStrategy;
    private final PricingStrategy pricingStrategy;

    public RideManager(DriverMatchingStrategy matchingStrategy, PricingStrategy pricingStrategy) {
        this.matchingStrategy = matchingStrategy;
        this.pricingStrategy = pricingStrategy;
        this.riders = new HashMap<>();
        this.drivers = new HashMap<>();
        this.rides = new HashMap<>();
    }

    public void addRider(String id, String name, String phone, Location location) {
        riders.putIfAbsent(id, new Rider(id, name, phone, location));
    }

    public void addDriver(String id, String name, String phone, String vehicleNo, Location location) {
        drivers.putIfAbsent(id, new Driver(id, name, phone, vehicleNo, location));
    }

    public Ride requestRide(String riderId, Location source, Location destination) {

        Rider rider = riders.get(riderId);
        if (rider == null) throw new RuntimeException("Rider not found");
        // update rider location
        rider.setCurrentLocation(source);
        // match driver
        Driver driver = matchDriver(rider);
        if (driver == null) throw new RuntimeException("No drivers available");
        String rideId = UUID.randomUUID().toString();
        Ride ride = new Ride(rideId, rider, source, destination);
        ride.setDriver(driver);
        ride.setStatus(RideStatus.ACCEPTED);
        // mark driver unavailable
        driver.setAvailable(false);
        // calculate fare
        double fare = pricingStrategy.calculateFare(source, destination);
        ride.setFare(fare);
        rides.put(rideId, ride);
        System.out.println("Ride booked with Driver: " + driver.getName() + " for User: " + riderId + " with fare " + fare);
        return ride;
    }

    private Driver matchDriver(Rider rider) {
        return matchingStrategy.findDriver(rider, new ArrayList<>(drivers.values()));
    }

    public void startRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new RuntimeException("Ride not found");
        Driver driver = ride.getDriver();
        Rider rider = ride.getRider();
        ride.setStatus(RideStatus.IN_PROGRESS);
        System.out.println("Ride started: " + rideId + " with driver: " + driver.getUserId() + " for user " + rider.getUserId());
    }

    public void completeRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new RuntimeException("Ride not found");
        Driver driver = ride.getDriver();
        Rider rider = ride.getRider();
        ride.setStatus(RideStatus.COMPLETED);
        // make driver available again
        ride.getDriver().setAvailable(true);
        System.out.println("Ride completed Fare:: " + ride.getFare() + " with driver: " + driver.getUserId() + " for user " + rider.getUserId());
    }

}

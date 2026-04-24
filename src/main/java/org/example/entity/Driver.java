package org.example.entity;

public class Driver extends User {
    private String vehicleNumber;
    private Location currentLocation;
    private boolean isAvailable;
    private double rating;

    public Driver(String userId, String name, String phoneNumber, String vehicleNumber, Location location) {
        super(userId, name, phoneNumber);
        this.vehicleNumber = vehicleNumber;
        this.currentLocation = location;
        this.isAvailable = true;
        this.rating = 5.0;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}

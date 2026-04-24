package org.example.entity;

public class Rider extends User {
    private Location currentLocation;

    public Rider(String userId, String name, String phoneNumber, Location location) {
        super(userId, name, phoneNumber);
        this.currentLocation = location;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }
}

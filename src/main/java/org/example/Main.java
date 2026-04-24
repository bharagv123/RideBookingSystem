package org.example;

import org.example.entity.Location;
import org.example.entity.Ride;
import org.example.service.DefaultPricingStrategy;
import org.example.service.NearestDriverMatchingStrategy;
import org.example.service.RideManager;

public class Main {
    public static void main(String[] args) {
        RideManager rideManager = new RideManager(new NearestDriverMatchingStrategy(), new DefaultPricingStrategy());

        Location r1Location = new Location(6.9716, 71.5946);
        rideManager.addRider("R1", "Bhargav", "9999999999", r1Location);

        Location r2Location = new Location(6.9716, 71.5946);
        rideManager.addRider("R2", "Teja", "9993539999", r2Location);

        rideManager.addDriver("D1", "Driver1", "8888888888", "KA01AB1234", new Location(11.9616, 77.5846));
        rideManager.addDriver("D2", "Driver2", "7777777777", "KA02CD5678", new Location(10.9816, 72.6046));
        rideManager.addDriver("D3", "Driver3", "9077777777", "KA02CD5699", new Location(22.9816, 68.6046));


        Location r1DestLocation = new Location(12.9352, 77.6245);
        Ride ride1 = rideManager.requestRide("R1", r1Location, r1DestLocation);

        Location r2DestLocation = new Location(15.9352, 75.6245);
        Ride ride2 = rideManager.requestRide("R2", r2Location, r2DestLocation);

        rideManager.startRide(ride1.getRideId());
        rideManager.completeRide(ride1.getRideId());

        rideManager.startRide(ride2.getRideId());
        rideManager.completeRide(ride2.getRideId());

    }
}
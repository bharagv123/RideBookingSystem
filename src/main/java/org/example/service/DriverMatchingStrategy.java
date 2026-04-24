package org.example.service;

import org.example.entity.Driver;
import org.example.entity.Rider;

import java.util.List;

public interface DriverMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}

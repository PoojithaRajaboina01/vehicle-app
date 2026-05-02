package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner {

    @Autowired
    private VehicleRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) {

        // INSERT
        Vehicle v = new Vehicle("Car", "EV", new Date(), "Available", 1200000);
        repo.save(v);

        // UPDATE
        Vehicle vehicle = repo.findById(1).orElse(null);

        if (vehicle != null) {
            vehicle.setName("Updated Car");
            vehicle.setStatus("Sold");
            repo.save(vehicle);
        }
    }
}
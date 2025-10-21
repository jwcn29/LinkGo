package com.linkgo.repository;

import com.linkgo.model.Ride;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * RideRepository
 * Responsabilidad: Manejar la lista de viajes (lectura, escritura, búsqueda).
 */
public class RideRepository {
    private static RideRepository instance;
    private List<Ride> rides;

    private RideRepository() {
        rides = new ArrayList<>();
    }

    public static synchronized RideRepository getInstance() {
        if (instance == null) {
            instance = new RideRepository();
        }
        return instance;
    }

    public void addRide(Ride ride) {
        rides.add(ride);
    }

    public List<Ride> searchRides(String origin, String destination, Date date) {
        List<Ride> results = new ArrayList<>();
        for (Ride ride : rides) {
            boolean matches = (origin == null || ride.getOrigin().equalsIgnoreCase(origin)) &&
                    (destination == null || ride.getDestination().equalsIgnoreCase(destination)) &&
                    (date == null || ride.getDate().equals(date));
            if (matches) results.add(ride);
        }
        return results;
    }

    public List<Ride> getAllRides() {
        return rides;
    }
}

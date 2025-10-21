package com.linkgo.controller;

import com.linkgo.model.Ride;
import com.linkgo.model.Offer;

import java.util.ArrayList;
import java.util.List;

public class RideController {

    private List<Ride> rides;

    // Constructor
    public RideController() {
        this.rides = new ArrayList<>();
    }

    // 🔹 Crear un nuevo viaje
    public void createRide(Ride ride) {
        rides.add(ride);
    }

    // 🔹 Buscar viajes por origen o destino (simulación)
    public List<Ride> searchRides(String origin, String destination) {
        List<Ride> results = new ArrayList<>();
        for (Ride ride : rides) {
            if ((ride.getOrigin() != null && ride.getOrigin().equalsIgnoreCase(origin)) ||
                    (ride.getDestination() != null && ride.getDestination().equalsIgnoreCase(destination))) {
                results.add(ride);
            }
        }
        return results;
    }

    // 🔹 Aceptar viaje directamente (pasajero acepta viaje disponible)
    public void acceptRide(String rideId, String passengerId) {
        for (Ride ride : rides) {
            if (ride.getId() != null && ride.getId().equals(rideId)) {
                ride.setPassengerId(passengerId);
                ride.setStatus("accepted");
            }
        }
    }

    // 🔹 Completar viaje (conductor marca como completado)
    public void completeRide(String rideId) {
        for (Ride ride : rides) {
            if (ride.getId() != null && ride.getId().equals(rideId)) {
                ride.setStatus("completed");
            }
        }
    }

    // 🔹 Obtener historial de viajes (por conductor o pasajero)
    public List<Ride> getRideHistory(String userId) {
        List<Ride> history = new ArrayList<>();
        for (Ride ride : rides) {
            if ((ride.getDriverId() != null && ride.getDriverId().equals(userId)) ||
                    (ride.getPassengerId() != null && ride.getPassengerId().equals(userId))) {
                history.add(ride);
            }
        }
        return history;
    }

    // 🔹 Eliminar viaje (si se cancela)
    public void cancelRide(String rideId) {
        rides.removeIf(ride -> ride.getId() != null && ride.getId().equals(rideId));
    }

    // 🔹 Obtener todos los viajes
    public List<Ride> getAllRides() {
        return rides;
    }

    // 🔹 Hacer una oferta para un viaje (pasajero)
    public void makeOffer(String rideId, Offer offer) {
        for (Ride ride : rides) {
            if (ride.getId() != null && ride.getId().equals(rideId)) {
                if (ride.getOffers() == null) {
                    ride.setOffers(new ArrayList<>());
                }
                ride.getOffers().add(offer);
            }
        }
    }

    // 🔹 Responder a una oferta (conductor acepta o rechaza)
    public void respondOffer(String rideId, String offerId, boolean accept) {
        for (Ride ride : rides) {
            if (ride.getId() != null && ride.getId().equals(rideId) && ride.getOffers() != null) {
                for (Offer offer : ride.getOffers()) {
                    if (offer.getId() != null && offer.getId().equals(offerId)) {
                        offer.setStatus(accept ? "accepted" : "rejected");
                        if (accept) {
                            ride.setPassengerId(offer.getPassengerId());
                            ride.setStatus("accepted");
                        }
                    }
                }
            }
        }
    }

}

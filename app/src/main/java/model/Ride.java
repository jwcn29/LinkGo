package com.linkgo.model;

import java.util.ArrayList;
import java.util.List;

public class Ride {

    private String id;
    private String origin;
    private String destination;
    private String date;
    private String time;
    private String driverId;
    private String passengerId;
    private double price;
    private String status;
    private String vehicle;
    private String notes;
    private List<com.linkgo.model.Offer> offers;
    private Double latitude;
    private Double longitude;
    private String type; // Nuevo campo para tipo de viaje ("driver", "passenger", etc.)

    // Constructor vacío
    public Ride() {
        this.offers = new ArrayList<>();
        this.type = "";
    }

    // Constructor completo
    public Ride(String id, String origin, String destination, String date, String time, String driverId,
                String passengerId, double price, String status, String vehicle, String notes,
                List<com.linkgo.model.Offer> offers, Double latitude, Double longitude, String type) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.time = time;
        this.driverId = driverId;
        this.passengerId = passengerId;
        this.price = price;
        this.status = status;
        this.vehicle = vehicle;
        this.notes = notes;
        this.offers = offers != null ? offers : new ArrayList<>();
        this.latitude = latitude;
        this.longitude = longitude;
        this.type = type;
    }

    // Constructor simple para pruebas
    public Ride(String origin, String destination, String date) {
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.time = "";
        this.driverId = "";
        this.passengerId = "";
        this.price = 0.0;
        this.status = "available";
        this.vehicle = "";
        this.notes = "";
        this.offers = new ArrayList<>();
        this.latitude = 0.0;
        this.longitude = 0.0;
        this.type = "";
    }

    // Getters y setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVehicle() { return vehicle; }
    public void setVehicle(String vehicle) { this.vehicle = vehicle; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public List<com.linkgo.model.Offer> getOffers() { return offers; }
    public void setOffers(List<com.linkgo.model.Offer> offers) { this.offers = offers; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}

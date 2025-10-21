package com.linkgo.model;

public class Payment {

    private String id;
    private String rideId;
    private String userId;
    private double amount;
    private String date;
    private String method; // "Efectivo", "Tarjeta", "Yape", etc.
    private String status; // "pendiente", "pagado", "fallido"

    public Payment() {
    }

    public Payment(String id, String rideId, String userId, double amount,
                   String date, String method, String status) {
        this.id = id;
        this.rideId = rideId;
        this.userId = userId;
        this.amount = amount;
        this.date = date;
        this.method = method;
        this.status = status;
    }

    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRideId() { return rideId; }
    public void setRideId(String rideId) { this.rideId = rideId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

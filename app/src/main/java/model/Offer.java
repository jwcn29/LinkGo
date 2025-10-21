package com.linkgo.model;

public class Offer {

    private String id;
    private String passengerId;
    private double offeredPrice;
    private String status; // "pending", "accepted", "rejected"

    public Offer() {}

    public Offer(String id, String passengerId, double offeredPrice, String status) {
        this.id = id;
        this.passengerId = passengerId;
        this.offeredPrice = offeredPrice;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPassengerId() { return passengerId; }
    public void setPassengerId(String passengerId) { this.passengerId = passengerId; }

    public double getOfferedPrice() { return offeredPrice; }
    public void setOfferedPrice(double offeredPrice) { this.offeredPrice = offeredPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isAccepted() { return "accepted".equalsIgnoreCase(status); }
    public boolean isPending() { return "pending".equalsIgnoreCase(status); }
}

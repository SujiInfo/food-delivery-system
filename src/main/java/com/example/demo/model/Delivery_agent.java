package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Delivery_agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String availabilityStatus;

    private int activeOrders;

    private double rating;

    public Delivery_agent() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public int getActiveOrders() {
        return activeOrders;
    }

    public double getRating() {
        return rating;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public void setActiveOrders(int activeOrders) {
        this.activeOrders = activeOrders;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
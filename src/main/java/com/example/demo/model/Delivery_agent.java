package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Delivery_agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String availabilityStatus; // AVAILABLE / BUSY

    private int activeOrders;

    private double rating;

    // getters & setters
}
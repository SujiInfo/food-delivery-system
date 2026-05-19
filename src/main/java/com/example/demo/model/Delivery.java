package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Delivery_agent agent;

    private LocalDateTime pickupTime;
    private LocalDateTime deliveryTime;

    private Long delayMinutes;
}
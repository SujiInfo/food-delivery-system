package com.example.demo.repository;

import com.example.demo.model.Delivery_agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Delivery_agentrepository extends JpaRepository<Delivery_agent, Long> {

    List<Delivery_agent> findByAvailabilityStatus(String status);
}
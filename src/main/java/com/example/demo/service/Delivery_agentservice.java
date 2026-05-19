package com.example.demo.service;

import com.example.demo.model.Delivery_agent;
import com.example.demo.repository.Delivery_agentrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Delivery_agentservice {

    @Autowired
    private Delivery_agentrepository repo;

    // SAVE AGENT
    public Delivery_agent save(Delivery_agent a) {
        return repo.save(a);
    }

    // GET ALL AGENTS
    public List<Delivery_agent> getAll() {
        return repo.findAll();
    }

    // GET AVAILABLE AGENT (IMPORTANT FOR ASSIGNMENT)
    public Delivery_agent findAvailableAgent() {
        return repo.findByAvailabilityStatus("AVAILABLE")
                .stream()
                .findFirst()
                .orElse(null);
    }

    // UPDATE AGENT STATUS
    public Delivery_agent update(Delivery_agent a) {
        return repo.save(a);
    }
}

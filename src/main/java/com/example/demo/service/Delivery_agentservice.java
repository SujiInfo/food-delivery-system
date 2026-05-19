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

    public Delivery_agent save(Delivery_agent a) {
        return repo.save(a);
    }

    public List<Delivery_agent> getAll() {
        return repo.findAll();
    }

    public void makeAvailable(Long id) {

        Delivery_agent agent = repo.findById(id).orElse(null);

        if (agent != null) {
            agent.setAvailabilityStatus("AVAILABLE");
            agent.setActiveOrders(0);

            repo.save(agent);
        }
    }
}

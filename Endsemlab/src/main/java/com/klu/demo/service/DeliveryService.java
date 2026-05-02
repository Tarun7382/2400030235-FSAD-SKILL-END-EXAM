package com.klu.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.demo.model.Delivery;
import com.klu.demo.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repo;

    public Delivery add(Delivery d) {
        if (d.getDeliveryId() == null) {
            throw new RuntimeException("ID required");
        }
        return repo.save(d);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
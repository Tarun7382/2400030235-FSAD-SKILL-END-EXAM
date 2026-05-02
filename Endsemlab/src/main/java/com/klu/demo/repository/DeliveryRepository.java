package com.klu.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.demo.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
}
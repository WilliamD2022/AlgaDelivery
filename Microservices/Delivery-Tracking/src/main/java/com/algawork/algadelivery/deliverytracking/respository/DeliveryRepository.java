package com.algawork.algadelivery.deliverytracking.respository;

import com.algawork.algadelivery.deliverytracking.domain.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeliveryRepository
        extends JpaRepository<Delivery, UUID> {
}
package com.algawork.algadelivery.deliverytracking.domain.model;

import com.algawork.algadelivery.deliverytracking.domain.excpetion.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryTest {

    @Test
    void shouldChangeStatusToPlaced() {
        Delivery delivery = Delivery.draft();

        delivery.editPreparationDetails(createdValidPreparationDetails());
        delivery.place();

        assertEquals(DeliveryStatus.WAITING_FOR_COURIER, delivery.getStatus());
        assertNotNull(delivery.getPlacedAt());
    }

    private Delivery.PreparationDetails createdValidPreparationDetails() {
        ContactPoint sender = ContactPoint.builder()
                .zipCode("00000-000")
                .street("Rua São Paulo")
                .number("501")
                .complement("Sala 401")
                .name("Joao da Silva")
                .phone("(41) 98525-4321")
                .build();

        ContactPoint recipient = ContactPoint.builder()
                .zipCode("00456-789")
                .street("Rua Atibaia")
                .number("655")
                .complement("Sala 401")
                .name("Joao da Silva")
                .phone("(11) 90000-1234")
                .build();

        return Delivery.PreparationDetails.builder()
                .sender(sender)
                .recipient(recipient)
                .distanceFee(new BigDecimal("25.00"))
                .courierPayout(new BigDecimal("56.54"))
                .expectedDeliveryTime(Duration.ofMinutes(5)) // <- Duration
                .build();
    }


    @Test
    void shouldNotPlaced() {
        Delivery delivery = Delivery.draft();
        assertThrows(DomainException.class,() ->{
            delivery.place();

                });

        assertEquals(DeliveryStatus.DRAFT, delivery.getStatus());
        assertNull(delivery.getPlacedAt());
    }
}

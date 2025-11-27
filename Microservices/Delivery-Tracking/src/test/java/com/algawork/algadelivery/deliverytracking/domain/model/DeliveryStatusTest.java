package com.algawork.algadelivery.deliverytracking.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeliveryStatusTest {

    @Test
    void draft_canChangeToWaitingForCourier() {
        assertTrue(
                DeliveryStatus.DRAFT.canChangeTo(DeliveryStatus.WAITING_FOR_COURIER)
        );
    }

    @Test
    void draft_canNotChangeToInTransit() {
        // DRAFT não pode mudar para IN_TRANSIT diretamente
        assertFalse(
                DeliveryStatus.DRAFT.canChangeTo(DeliveryStatus.IN_TRANSIT)
        );
    }
}

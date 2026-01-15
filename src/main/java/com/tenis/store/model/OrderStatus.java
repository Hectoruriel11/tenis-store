package com.tenis.store.model;

public enum OrderStatus {
    PENDING_CONFIRMATION, // cliente pide
    CONFIRMED,            // vendedor acepta
    REJECTED,             // vendedor no tiene stock
    IN_PREPARATION,
    READY_FOR_DELIVERY,
    DELIVERED,
    CANCELLED
}

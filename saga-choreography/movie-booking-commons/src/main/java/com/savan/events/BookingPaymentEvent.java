package com.savan.events;

public record BookingPaymentEvent(String bookingId, boolean paymentCompleted, long amount) {
}

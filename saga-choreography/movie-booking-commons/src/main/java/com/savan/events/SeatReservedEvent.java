package com.savan.events;

public record SeatReservedEvent(String bookingId, boolean reserved, long amount) {}
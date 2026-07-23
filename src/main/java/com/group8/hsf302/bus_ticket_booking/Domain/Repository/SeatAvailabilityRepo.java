package com.group8.hsf302.bus_ticket_booking.Domain.Repository;

import com.group8.hsf302.bus_ticket_booking.Domain.Model.SeatAvailability;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Repository dùng chung cho Customer và Staff.
 */
public interface SeatAvailabilityRepo {

    // ===== Customer =====

    long countUnavailableSeats(
            UUID tripId,
            LocalDateTime now
    );

    List<String> findOccupiedSeatCodes(
            UUID tripId,
            LocalDateTime now
    );

    List<String> findTakenSeatCodesByOthers(
            UUID tripId,
            List<String> seatCodes,
            LocalDateTime now,
            UUID accountId
    );

    List<SeatAvailability> findActiveHolds(
            UUID tripId,
            UUID accountId,
            LocalDateTime now
    );

    int deleteExpiredHolds(
            LocalDateTime now
    );

    int deleteHoldsOfAccount(
            UUID tripId,
            UUID accountId
    );

    List<SeatAvailability> findByBookingId(
            UUID bookingId
    );

    SeatAvailability save(
            SeatAvailability seatAvailability
    );

    void delete(
            SeatAvailability seatAvailability
    );

    // ===== Staff =====

    List<SeatAvailability> findOverlappingSegments(
            UUID tripId,
            Integer pickupOrder,
            Integer dropoffOrder
    );

    List<SeatAvailability> lockOverlappingSegments(
            UUID tripId,
            List<String> seatCodes,
            Integer pickupOrder,
            Integer dropoffOrder
    );

    List<SeatAvailability> findByBookingDetailIds(
            List<UUID> bookingDetailIds
    );

    List<SeatAvailability> findExpiredHeldSeats(
            LocalDateTime now
    );

    List<SeatAvailability> saveAll(
            List<SeatAvailability> seats
    );
}
package com.group8.hsf302.bus_ticket_booking.Domain.Repository;

import com.group8.hsf302.bus_ticket_booking.Domain.Model.Trip;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository dùng chung cho Customer, Driver, Admin và Staff.
 */
public interface TripRepo {

    // ===== Customer =====

    List<Trip> searchAvailable(
            String destinationFrom,
            String destinationTo,
            LocalDateTime startOfDay,
            LocalDateTime endOfDay
    );

    // ===== Staff =====

    List<Trip> searchAvailableTrips(
            String from,
            String to,
            LocalDateTime start,
            LocalDateTime end
    );

    // ===== Dùng chung =====

    Optional<Trip> findById(UUID id);

    Trip save(Trip trip);

    // ===== Driver =====

    List<Trip> findByDriverName(String driverName);

    // ===== Admin =====

    Page<Trip> findAll(Pageable pageable);

    Page<Trip> findByRouteNameContainingIgnoreCase(
            String name,
            Pageable pageable
    );

    void delete(Trip trip);

    // ===== Gợi ý tìm kiếm =====

    List<String> findDistinctDepartureCities();

    List<String> findDistinctArrivalCities();
}
package com.group8.hsf302.bus_ticket_booking.Infrastructure.Persistence.Trip;

import com.group8.hsf302.bus_ticket_booking.Domain.Enum.TripStatus;
import com.group8.hsf302.bus_ticket_booking.Domain.Model.Trip;
import com.group8.hsf302.bus_ticket_booking.Domain.Repository.TripRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TripRepoImpl implements TripRepo {

    private final TripJpaRepo tripJpaRepo;

    public TripRepoImpl(
            TripJpaRepo tripJpaRepo
    ) {
        this.tripJpaRepo = tripJpaRepo;
    }

    // ===== Customer =====

    @Override
    public List<Trip> searchAvailable(
            String destinationFrom,
            String destinationTo,
            LocalDateTime startOfDay,
            LocalDateTime endOfDay
    ) {
        return tripJpaRepo
                .findByStatusAndDestinationFromIgnoreCaseAndDestinationToIgnoreCaseAndDepartureTimeBetweenOrderByDepartureTimeAsc(
                        TripStatus.SCHEDULED,
                        destinationFrom,
                        destinationTo,
                        startOfDay,
                        endOfDay
                );
    }

    // ===== Staff =====

    @Override
    public List<Trip> searchAvailableTrips(
            String from,
            String to,
            LocalDateTime start,
            LocalDateTime end
    ) {
        return tripJpaRepo.searchAvailableTrips(
                from,
                to,
                start,
                end,
                TripStatus.SCHEDULED
        );
    }

    // ===== Dùng chung =====

    @Override
    public Optional<Trip> findById(
            UUID id
    ) {
        return tripJpaRepo.findById(id);
    }

    @Override
    public Trip save(
            Trip trip
    ) {
        return tripJpaRepo.save(trip);
    }

    // ===== Driver =====

    @Override
    public List<Trip> findByDriverName(
            String driverName
    ) {
        return tripJpaRepo.findByDriverName(
                driverName
        );
    }

    // ===== Admin =====

    @Override
    public Page<Trip> findAll(
            Pageable pageable
    ) {
        return tripJpaRepo.findAll(pageable);
    }

    @Override
    public Page<Trip> findByRouteNameContainingIgnoreCase(
            String name,
            Pageable pageable
    ) {
        return tripJpaRepo
                .findByRouteNameContainingIgnoreCase(
                        name,
                        pageable
                );
    }

    @Override
    public void delete(
            Trip trip
    ) {
        tripJpaRepo.delete(trip);
    }

    // ===== Gợi ý tìm kiếm =====

    @Override
    public List<String> findDistinctDepartureCities() {
        return tripJpaRepo.findDistinctDepartureCities();
    }

    @Override
    public List<String> findDistinctArrivalCities() {
        return tripJpaRepo.findDistinctArrivalCities();
    }
}
package com.group8.hsf302.bus_ticket_booking.Infrastructure.Persistence.SeatAvailability;

import com.group8.hsf302.bus_ticket_booking.Domain.Enum.SeatStatus;
import com.group8.hsf302.bus_ticket_booking.Domain.Model.SeatAvailability;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface SeatAvailabilityJpaRepo
        extends JpaRepository<SeatAvailability, UUID> {

    // ===== Customer =====

    long countByTripIdAndBookingDetailIsNotNull(
            UUID tripId
    );

    @Query("""
            select count(s)
            from SeatAvailability s
            where s.trip.id = :tripId
              and (
                    s.bookingDetail is not null
                    or s.heldUntil > :now
                  )
            """)
    long countUnavailableSeats(
            @Param("tripId") UUID tripId,
            @Param("now") LocalDateTime now
    );

    @Query("""
            select s.seatCode
            from SeatAvailability s
            where s.trip.id = :tripId
              and (
                    s.bookingDetail is not null
                    or s.heldUntil > :now
                  )
            """)
    List<String> findOccupiedSeatCodes(
            @Param("tripId") UUID tripId,
            @Param("now") LocalDateTime now
    );

    @Query("""
            select s.seatCode
            from SeatAvailability s
            where s.trip.id = :tripId
              and s.seatCode in :seatCodes
              and (
                    s.bookingDetail is not null
                    or (
                        s.heldUntil > :now
                        and s.heldByAccountId <> :accountId
                    )
                  )
            """)
    List<String> findTakenSeatCodesByOthers(
            @Param("tripId") UUID tripId,
            @Param("seatCodes") List<String> seatCodes,
            @Param("now") LocalDateTime now,
            @Param("accountId") UUID accountId
    );

    @Query("""
            select s
            from SeatAvailability s
            where s.trip.id = :tripId
              and s.bookingDetail is null
              and s.heldByAccountId = :accountId
              and s.heldUntil > :now
            """)
    List<SeatAvailability> findActiveHolds(
            @Param("tripId") UUID tripId,
            @Param("accountId") UUID accountId,
            @Param("now") LocalDateTime now
    );

    @Modifying
    @Query("""
            delete from SeatAvailability s
            where s.bookingDetail is null
              and s.heldUntil <= :now
            """)
    int deleteExpiredHolds(
            @Param("now") LocalDateTime now
    );

    @Modifying
    @Query("""
            delete from SeatAvailability s
            where s.trip.id = :tripId
              and s.bookingDetail is null
              and s.heldByAccountId = :accountId
            """)
    int deleteHoldsOfAccount(
            @Param("tripId") UUID tripId,
            @Param("accountId") UUID accountId
    );

    List<SeatAvailability> findByBookingDetailBookingId(
            UUID bookingId
    );

    // ===== Staff =====

    @Query("""
            select s
            from SeatAvailability s
            where s.trip.id = :tripId
              and s.startStationOrder < :dropoffOrder
              and s.endStationOrder > :pickupOrder
            order by s.seatCode, s.startStationOrder
            """)
    List<SeatAvailability> findOverlappingSegments(
            @Param("tripId") UUID tripId,
            @Param("pickupOrder") Integer pickupOrder,
            @Param("dropoffOrder") Integer dropoffOrder
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(
            @QueryHint(
                    name = "jakarta.persistence.lock.timeout",
                    value = "5000"
            )
    )
    @Query("""
            select s
            from SeatAvailability s
            where s.trip.id = :tripId
              and s.seatCode in :seatCodes
              and s.startStationOrder < :dropoffOrder
              and s.endStationOrder > :pickupOrder
            order by s.seatCode, s.startStationOrder
            """)
    List<SeatAvailability> lockOverlappingSegments(
            @Param("tripId") UUID tripId,
            @Param("seatCodes") List<String> seatCodes,
            @Param("pickupOrder") Integer pickupOrder,
            @Param("dropoffOrder") Integer dropoffOrder
    );

    @Query("""
            select s
            from SeatAvailability s
            where s.bookingDetail.id in :detailIds
            """)
    List<SeatAvailability> findByBookingDetailIds(
            @Param("detailIds") List<UUID> detailIds
    );

    List<SeatAvailability> findByStatusAndHoldExpiredAtLessThanEqual(
            SeatStatus status,
            LocalDateTime now
    );
}
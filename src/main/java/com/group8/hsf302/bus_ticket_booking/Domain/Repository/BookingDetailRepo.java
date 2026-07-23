package com.group8.hsf302.bus_ticket_booking.Domain.Repository;

import com.group8.hsf302.bus_ticket_booking.Domain.Model.BookingDetail;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository cho BookingDetail.
 * Dùng chung cho Customer, Driver và Staff.
 */
public interface BookingDetailRepo {

    BookingDetail save(BookingDetail bookingDetail);

    List<BookingDetail> saveAll(
            List<BookingDetail> details
    );

    List<BookingDetail> findByBookingId(
            UUID bookingId
    );

    Optional<BookingDetail> findById(
            UUID id
    );

    List<BookingDetail> findAll();

    void delete(
            BookingDetail bookingDetail
    );
}
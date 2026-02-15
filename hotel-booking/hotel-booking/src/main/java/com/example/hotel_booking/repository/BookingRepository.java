package com.example.hotel_booking.repository;

import com.example.hotel_booking.model.Booking;
import com.example.hotel_booking.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT b FROM Booking b " +
            "WHERE b.room = :room " +
            "AND b.status IN ('CONFIRMED', 'CHECKED_IN') " +
            "AND b.checkinDate < :checkout " +
            "AND b.checkoutDate > :checkin")
    List<Booking> findOverlappingBookings(
            @Param("room") Room room,
            @Param("checkin") LocalDate checkin,
            @Param("checkout") LocalDate checkout
    );

}
package com.example.hotel_booking.service;

import com.example.hotel_booking.model.Booking;

public interface BookingService {

    Booking createBooking(Booking booking);

    Booking confirmBooking(Long id);

    Booking checkIn(Long id);

    Booking checkOut(Long id);

    Booking completeBooking(Long id);

    Booking cancelBooking(Long id);
}
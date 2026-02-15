package com.example.hotel_booking.service.impl;

import com.example.hotel_booking.Enums.BookingStatus;
import com.example.hotel_booking.exceptions.ResourceNotFoundException;
import com.example.hotel_booking.model.Booking;
import com.example.hotel_booking.model.Customer;
import com.example.hotel_booking.model.Room;
import com.example.hotel_booking.repository.BookingRepository;
import com.example.hotel_booking.repository.CustomerRepository;
import com.example.hotel_booking.repository.RoomRepository;
import com.example.hotel_booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Booking createBooking(Booking booking) {

        // Fetch Room
        Room room = roomRepository.findById(booking.getRoom().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        // Fetch Customer
        Customer customer = customerRepository.findById(booking.getCustomer().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        // Assign full objects
        booking.setRoom(room);
        booking.setCustomer(customer);

        // Check-in != Check-out
        if (booking.getCheckinDate().equals(booking.getCheckoutDate())) {
            throw new RuntimeException("Check-in and checkout cannot be the same day");
        }

        // Check overlapping bookings
        List<Booking> overlapping = bookingRepository.findOverlappingBookings(
                room,
                booking.getCheckinDate(),
                booking.getCheckoutDate()
        );

        if (!overlapping.isEmpty()) {
            throw new RuntimeException("Room not available for selected dates");
        }

        booking.setStatus(BookingStatus.PENDING);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking confirmBooking(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking checkIn(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus(BookingStatus.CHECKED_IN);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking checkOut(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus(BookingStatus.CHECKED_OUT);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking completeBooking(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus(BookingStatus.COMPLETED);
        return bookingRepository.save(booking);
    }

    @Override
    public Booking cancelBooking(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    private Booking getBooking(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking Not Found"));
    }
}
package com.carrental.carrental.services;

import com.carrental.carrental.dto.BookingDTO;
import com.carrental.carrental.model.Booking;

import java.util.List;

public interface BookingService {
    Booking createBooking(BookingDTO dto);
    List<Booking> getAllBookings();
    Booking getBooking(Long id);
}

package com.carrental.carrental.services;

import com.carrental.carrental.dto.BookingDTO;
import com.carrental.carrental.model.Booking;
import com.carrental.carrental.model.Car;
import com.carrental.carrental.model.Customer;
import com.carrental.carrental.repository.BookingRepository;
import com.carrental.carrental.repository.CarRepository;
import com.carrental.carrental.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepo;
    private final CustomerRepository customerRepo;
    private final CarRepository carRepo;

    @Override
    public Booking createBooking(BookingDTO dto) {
        Customer customer = customerRepo.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Car car = carRepo.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        long days = ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate());
        double totalPrice = days * car.getPrice();

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setCar(car);
        booking.setStartDate(dto.getStartDate());
        booking.setEndDate(dto.getEndDate());
        booking.setTotalPrice(totalPrice);
        booking.setStatus("PENDING");

        return bookingRepo.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    @Override
    public Booking getBooking(Long id) {
        return bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
}

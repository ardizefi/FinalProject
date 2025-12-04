package com.carrental.carrental.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDTO {
    private Long customerId;
    private Long carId;
    private LocalDate startDate;
    private LocalDate endDate;
}

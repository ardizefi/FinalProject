package com.carrental.carrental.dto;


import com.carrental.carrental.model.Status;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarDTO {

        private Long id;

        @NotBlank(message = "Brand is required")
        private String brand;

        @NotBlank(message = "Model is required")
        private String model;

        @NotBlank(message = "Color is required")
        private String color;

        @Min(value = 1980, message = "Year must be at least 1980")
        @Max(value = 2030, message = "Year cannot be greater than 2030")
        private int year;

        @Positive(message = "Price must be greater than zero")
        private double price;

        @NotBlank(message = "License plate is required")
        @Size(min = 3, message = "License plate must have at least 3 characters")
        private String licensePlate;

        @NotNull(message = "Status is required")
        private Status status;

 }

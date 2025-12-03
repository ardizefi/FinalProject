package com.carrental.carrental.services;

import com.carrental.carrental.dto.CarDTO;
import com.carrental.carrental.model.Car;

import java.util.List;

public interface CarService {
    CarDTO createCar (CarDTO dto);
    CarDTO getCarById(Long id);
    List<CarDTO> getAllCars();
    CarDTO updateCar(Long id, CarDTO dto);
    void deleteCar(Long id);

}

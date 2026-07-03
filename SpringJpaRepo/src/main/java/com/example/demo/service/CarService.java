package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Car;

public interface CarService {

    List<Car> findAllCars();

    Car addCar(Car car);

    Car findCarById(Long id);

    Car updateCar(Long id, Car car);

    void deleteCarById(Long id);

    void deleteAllCars();

    boolean existsById(Long id);

    long countCars();
}

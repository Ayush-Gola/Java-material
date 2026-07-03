package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Car;
import com.example.demo.service.CarService;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService carService;

    @GetMapping
    public List<Car> getAllCars() {
        return carService.findAllCars();
    }

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        return carService.addCar(car);
    }

    @GetMapping("/{id}")
    public Car getCarById(@PathVariable Long id) {
        return carService.findCarById(id);
    }

    @PutMapping("/{id}")
    public Car updateCar(@PathVariable Long id, @RequestBody Car car) {
        return carService.updateCar(id, car);
    }

    @DeleteMapping("/{id}")
    public String deleteCarById(@PathVariable Long id) {
        carService.deleteCarById(id);
        return "Car deleted with id: " + id;
    }

    @DeleteMapping
    public String deleteAllCars() {
        carService.deleteAllCars();
        return "All cars deleted";
    }

    @GetMapping("/exists/{id}")
    public boolean existsById(@PathVariable Long id) {
        return carService.existsById(id);
    }

    @GetMapping("/count")
    public long countCars() {
        return carService.countCars();
    }
}

package com.example.carcrud.service;

import com.example.carcrud.entity.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private List<Car> cars = new ArrayList<>();

    public CarService() {
        // Sample data
        cars.add(new Car(1, "Toyota", "Corolla", 20000));
        cars.add(new Car(2, "Honda", "Civic", 22000));
    }

    public List<Car> getAllCars() {
        return cars;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public Car getCarById(int id) {
        return cars.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public void updateCar(Car updatedCar) {
        for (Car c : cars) {
            if (c.getId() == updatedCar.getId()) {
                c.setBrand(updatedCar.getBrand());
                c.setModel(updatedCar.getModel());
                c.setPrice(updatedCar.getPrice());
                break;
            }
        }
    }

    public void deleteCar(int id) {
        cars.removeIf(c -> c.getId() == id);
    }
}

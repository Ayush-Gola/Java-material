package com.example.carcrud.controller;

import com.example.carcrud.entity.Car;
import com.example.carcrud.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/cars")
    public String listCars(Model model) {
        model.addAttribute("cars", service.getAllCars());
        return "list-cars";
    }

    @GetMapping("/cars/add")
    public String addCarForm(Model model) {
        model.addAttribute("car", new Car());
        return "add-car";
    }

    @PostMapping("/cars/add")
    public String saveCar(@ModelAttribute Car car) {
        service.addCar(car);
        return "redirect:/cars";
    }

    @GetMapping("/cars/edit/{id}")
    public String editCarForm(@PathVariable int id, Model model) {
        Car car = service.getCarById(id);
        if (car != null) {
            model.addAttribute("car", car);
            return "edit-car";
        }
        return "redirect:/cars";
    }

    @PostMapping("/cars/edit")
    public String updateCar(@ModelAttribute Car car) {
        service.updateCar(car);
        return "redirect:/cars";
    }

    @GetMapping("/cars/delete/{id}")
    public String deleteCar(@PathVariable int id) {
        service.deleteCar(id);
        return "redirect:/cars";
    }
}

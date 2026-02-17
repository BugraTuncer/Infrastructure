package com.carcatalog.backend.controller;

import com.carcatalog.backend.entity.Car;
import com.carcatalog.backend.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Dönüş değerleri otomatik olarak json a dönüştürülüyor
@RequestMapping("/api/cars")
public class CarController {

    // Bağımlılık Enjeksiyonu (Dependency Injection)
    private final CarRepository carRepository;

    @Autowired
    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Tüm araçları getir (GET /api/cars)
    @GetMapping
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Yeni araç ekle (POST /api/cars)
    @PostMapping
    public Car createCar(@RequestBody Car car) {
        return carRepository.save(car);
    }
}
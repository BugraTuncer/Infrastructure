package com.carcatalog.backend.controller;

import com.carcatalog.backend.entity.Car;
import com.carcatalog.backend.repository.CarRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository carRepository;
    private final RabbitTemplate rabbitTemplate; // RabbitMQ aracı eklendi

    @Autowired
    public CarController(CarRepository carRepository, RabbitTemplate rabbitTemplate) {
        this.carRepository = carRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    @PostMapping
    public Car createCar(@RequestBody Car car) {
        // 1. Aracı veritabanına kaydet
        Car savedCar = carRepository.save(car);
        
        // 2. RabbitMQ'ya asenkron olarak mesaj fırlat
        String message = "Yeni araç eklendi: " + savedCar.getBrand() + " " + savedCar.getModel();
        rabbitTemplate.convertAndSend("car_created_queue", message);
        
        // 3. Kullanıcıya hemen cevap dön (Mail atılmasını vs. bekleme)
        return savedCar;
    }
}
package com.carcatalog.backend.repository;

import com.carcatalog.backend.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    // Şimdilik standart CRUD işlemleri yeterli.
    // İleride buraya "List<Car> findByBrand(String brand);" gibi özel sorgular ekleyebiliriz.
}
package com.example.carservice.repo;

import java.lang.StackWalker.Option;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.carservice.entity.Car;

import java.util.Optional;

@Repository
public interface CarRepo extends JpaRepository<Car,Long> {

 Optional<Car> findByRegistrationId(String registrationId);
 Optional<Car> findByBrandAndPrice(String brand, BigDecimal price);

}

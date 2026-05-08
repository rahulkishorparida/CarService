package com.example.carservice.service;


import java.util.Optional;

import com.example.carservice.dto.ApiResponse;
import com.example.carservice.dto.CarDeleteResponse;
import com.example.carservice.dto.CarInputRequest;
import com.example.carservice.dto.CarResponse;
import com.example.carservice.entity.Car;


public interface CarService {

    // CarResponse save(CarInputRequest request);

    // ApiResponse<CarDeleteResponse> delete(Long id);

    CarDeleteResponse delete(Long id);

    // Optional<Car> findByid(Long id);

    public CarResponse update(Long id, CarInputRequest request); 

  public ApiResponse<CarResponse> save(CarInputRequest request);
}

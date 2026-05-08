package com.example.carservice.serviceimpl;

import java.time.Instant;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.carservice.dto.ApiResponse;
import com.example.carservice.dto.CarDeleteResponse;
import com.example.carservice.dto.CarInputRequest;
import com.example.carservice.dto.CarResponse;
import com.example.carservice.entity.Car;
import com.example.carservice.globalexception.CarNotFoundException;
import com.example.carservice.mapping.CarMapper;
import com.example.carservice.repo.CarRepo;
import com.example.carservice.service.CarService;
import com.github.f4b6a3.ulid.UlidCreator;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CarServiceImpl implements CarService {

    private final CarMapper carMapper;
    private final CarRepo carRepo;

// @Override
// public CarResponse save(CarInputRequest request) {

//         Optional<Car> existing = carRepo.findByBrandAndPrice(
//             request.brand(), request.price());

//     if (existing.isPresent()) {
//         return carMapper.entityToDto(existing.get());
//     }

//     Car car = carMapper.dtoToEntity(request);

//     car.setRegistrationId(UlidCreator.getUlid().toString());

//     Car savedCar = carRepo.save(car);

//     return carMapper.entityToDto(savedCar);
// }
@Override
public ApiResponse<CarResponse> save(CarInputRequest request) {

    Optional<Car> existing = carRepo.findByBrandAndPrice(
            request.brand(), request.price());

    if (existing.isPresent()) {

        CarResponse response = carMapper.entityToDto(existing.get());

        return new ApiResponse<>(
                true,
                "Car data is already present",
                response,
                Instant.now()
        );
    }

    Car car = carMapper.dtoToEntity(request);
    car.setRegistrationId(UlidCreator.getUlid().toString());

    Car savedCar = carRepo.save(car);

    CarResponse response = carMapper.entityToDto(savedCar);

    return new ApiResponse<>(
            true,
            "Car created successfully",
            response,
            Instant.now()
    );
}

@Override
public CarDeleteResponse delete(Long id) {

    Car car = carRepo.findById(id)
            .orElseThrow(() -> new CarNotFoundException("Car not found with id: " + id));

    carRepo.delete(car);

    return new CarDeleteResponse(
            car.getId(),
            car.getBrand()
    );
}

@Override
public CarResponse update(Long id, CarInputRequest request) {

      Car car = carRepo.findById(id)
            .orElseThrow(() -> new CarNotFoundException("Car not found with id: " + id));

                carMapper.updateCarFromDto(request, car);

    Car updatedCar = carRepo.save(car);

    return carMapper.entityToDto(updatedCar);

}


}

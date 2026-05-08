package com.example.carservice.controller;

import java.time.Instant;
import java.util.Optional;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.carservice.dto.ApiResponse;
import com.example.carservice.dto.CarDeleteResponse;
import com.example.carservice.dto.CarInputRequest;
import com.example.carservice.dto.CarResponse;
import com.example.carservice.entity.Car;
import com.example.carservice.repo.CarRepo;
import com.example.carservice.service.CarService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/car")
@Validated
public class CarController {
    private final CarService carService;
    private final CarRepo carRepo;
    private CarResponse save;

    @GetMapping("/check")
    public ResponseEntity<?> check() {
        System.out.println("car");
        // return "Car service is working!";
        // return ResponseEntity.ok("Car service is working!");
       return ResponseEntity.status(HttpStatus.OK).body("Car service is working perfectly fine!");

    }

// @PostMapping("/save")
// public ResponseEntity<CarResponse> save(
//         @Valid @RequestBody CarInputRequest request) {

//    CarResponse save2 = carService.save(request);

//     return ResponseEntity
//             .status(HttpStatus.CREATED)
//             .body(save2);
// }

// @PostMapping("/save")
// public ResponseEntity<ApiResponse<CarResponse>> save(
//         @Valid @RequestBody CarInputRequest request) {

//     CarResponse car = carService.save(request);

//     ApiResponse<CarResponse> response = new ApiResponse<>(
//             true,
//             "Car created successfully",
//             car,
//             Instant.now()
//     );

//     return ResponseEntity
//             .status(HttpStatus.CREATED)
//             .body(response);
// }
@PostMapping("/save")
public ResponseEntity<ApiResponse<CarResponse>> save(
        @Valid @RequestBody CarInputRequest request) {

    ApiResponse<CarResponse> response = carService.save(request);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
}

@PutMapping("/{id}")
public ResponseEntity<ApiResponse<CarResponse>> update(
        @PathVariable Long id,
        @Valid @RequestBody CarInputRequest request) {

    CarResponse car = carService.update(id, request);

    ApiResponse<CarResponse> response = new ApiResponse<>(
            true,
            "Car updated successfully",
            car,
            Instant.now()
    );

    return ResponseEntity.ok(response);
}


// public ResponseEntity<ApiResponse> findbyreg(String regId){
//     Optional<Car> byRegistrationId = carRepo.findByRegistrationId(regId);


// }

@DeleteMapping("/{id}")
public ResponseEntity<ApiResponse<CarDeleteResponse>> delete(
        @Positive @PathVariable Long id) {

    CarDeleteResponse data = carService.delete(id);

    ApiResponse<CarDeleteResponse> response =
            new ApiResponse<>(
                    true,
                    "Car deleted successfully",
                    data,
                    Instant.now()
            );

    return ResponseEntity.ok(response);
}

    // return ResponseEntity.status(HttpStatus.GONE).body(carService.delete(id));
}



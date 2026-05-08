package com.example.carservice.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.carservice.dto.CarInputRequest;
import com.example.carservice.dto.CarResponse;
import com.example.carservice.entity.Car;

@Mapper(componentModel = "spring",
   nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
public interface CarMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "model", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "registrationId", ignore = true)
    @Mapping(target = "available", ignore = true)
    Car dtoToEntity(CarInputRequest request);

    CarResponse entityToDto(Car car);

    void updateCarFromDto( CarInputRequest request, @MappingTarget Car car);

    

}

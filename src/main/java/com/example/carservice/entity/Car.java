package com.example.carservice.entity;

import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "car")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String brand;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    // @Column(nullable = false)
    // private double price;

    @Column(nullable = false)
    private String model;

    private Instant createdAt;

    @Column(nullable = false)
    private Boolean available = true;   

    @Column(nullable = false, unique = true)
    private String registrationId; 

  @PrePersist
    public void prePersist() {
        if (this.model == null) {
            this.model = "M1";
        }
        if(this.createdAt== null) {
            this.createdAt = Instant.now();
        }
    }
}
// cd carservice
// .\mvnw clean package -DskipTests
// .\mvnw clean package

// .\mvnw clean compile
// .\mvnw spring-boot:run
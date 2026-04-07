package com.eblock.challenge.repository;

import com.eblock.challenge.domain.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface CarRepository extends Repository<Car, String>, JpaRepository<Car, String> {
}

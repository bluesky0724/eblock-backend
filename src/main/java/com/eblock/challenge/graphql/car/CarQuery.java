package com.eblock.challenge.graphql.car;

import com.eblock.challenge.domain.Car;
import com.eblock.challenge.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class CarQuery {

    private final CarRepository carRepository;

    @QueryMapping
    public Car car(@Argument String id) {
        return carRepository.findById(id).orElse(null);
    }
}
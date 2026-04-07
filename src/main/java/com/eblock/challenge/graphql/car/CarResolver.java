package com.eblock.challenge.graphql.car;

import com.eblock.challenge.domain.Car;
import com.eblock.challenge.repository.ModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
@SchemaMapping(typeName = "Car")
@RequiredArgsConstructor
public class CarResolver {

    private final ModelRepository modelRepository;

    @SchemaMapping
    public String makeName(Car car) {
        return car.getMake().getName();
    }

    @SchemaMapping
    public String modelName(Car car) {
        return modelRepository.findById(car.getModelId())
            .orElseThrow(() -> new RuntimeException("No model for you, sir!"))
            .getName();
    }
}
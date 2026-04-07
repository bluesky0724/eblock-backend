package com.eblock.challenge.graphql.car;

import com.eblock.challenge.domain.Car;
import com.eblock.challenge.domain.Color;
import com.eblock.challenge.domain.Make;
import com.eblock.challenge.graphql.InputError;
import com.eblock.challenge.repository.CarRepository;
import com.eblock.challenge.repository.MakeRepository;
import graphql.execution.DataFetcherResult;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class CarCreateMutation {

    private final CarRepository carRepository;
    private final MakeRepository makeRepository;

    @MutationMapping
    public DataFetcherResult<Car> carCreate(@Argument Color color, @Argument String makeId, @Argument String modelId) {

        final Optional<Make> make = makeRepository.findById(makeId);
        if (!make.isPresent()) {
            return DataFetcherResult.<Car>newResult()
                .error(new InputError("Invalid make ID"))
                .build();
        }

        // HANDLE ERRORS HERE (task #2)

        Car car = Car.builder()
            .id(UUID.randomUUID().toString())
            .color(color)
            .make(make.get())
            .modelId(modelId)
            .build();

        carRepository.save(car);

        return DataFetcherResult.<Car>newResult()
            .data(car)
            .build();
    }
}
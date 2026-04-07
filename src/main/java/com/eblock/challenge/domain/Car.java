package com.eblock.challenge.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "car")
public class Car {

    @Id
    @Column(name = "id")
    private String id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Color color;


    @ManyToOne
    @JoinColumn(name = "make_id", nullable = false, referencedColumnName = "id")
    private Make make;

    @Column(name = "model_id", nullable = false)
    private String modelId;

}

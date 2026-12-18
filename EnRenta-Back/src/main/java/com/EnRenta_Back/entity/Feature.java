package com.EnRenta_Back.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "features")
public class Feature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feature_id")
    private Long id;

    @NotBlank(message = "El nombre de la característica es obligatorio")
    @Column(name = "feature_name", nullable = false, unique = true)
    private String featureName;

    @NotBlank(message = "El ícono de la característica es obligatorio")
    @Column(name = "feature_icon", nullable = false)
    private String featureIcon;
}
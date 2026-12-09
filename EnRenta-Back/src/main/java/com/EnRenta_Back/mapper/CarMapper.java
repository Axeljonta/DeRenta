package com.EnRenta_Back.mapper;

import com.EnRenta_Back.dto.*;
import com.EnRenta_Back.entity.Car;
import com.EnRenta_Back.entity.CarImages;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {CategoryMapper.class}
)
public interface CarMapper {

    // Mapeo DTO Request -> Entity
    @Mapping(source = "images", target = "carImages")
    @Mapping(target = "features", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "category", ignore = true)
    Car toEntity(CarRequestDTO dto);

    // Mapeo de Entity -> DTO
    @Mapping(source = "carImages", target = "images")
    @Mapping(source = "features", target = "features")
    @Mapping(source = "category", target = "category")
    @Mapping(target = "mainImageUrl", expression = "java(getMainImageUrl(car))")
    CarResponseDTO toResponseDTO(Car car);

    List<CarResponseDTO> toResponseDTOList(List<Car> cars);

    // Mapeo de imágenes
    CarImageResponseDTO toImageResponseDTO(CarImages carImages);

    default String getMainImageUrl(Car car) {
        if (car.getCarImages() == null || car.getCarImages().isEmpty()) {
            return null;
        }
        return car.getCarImages().stream()
                .filter(img -> Boolean.TRUE.equals(img.getMainImage()))
                .map(CarImages::getImageUrl)
                .findFirst()
                .orElseGet(() -> car.getCarImages().get(0).getImageUrl());
    }
}
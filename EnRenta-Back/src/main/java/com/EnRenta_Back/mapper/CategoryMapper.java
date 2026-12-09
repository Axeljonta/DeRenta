package com.EnRenta_Back.mapper;

import com.EnRenta_Back.dto.CategoryRequestDTO;
import com.EnRenta_Back.dto.CategoryResponseDTO;
import com.EnRenta_Back.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    // Mapeo RequestDTO -> Entity
    @Mapping(target = "id", ignore = true)
    Category toEntity(CategoryRequestDTO dto);

    // Mapeo Entity -> ResponseDTO
    CategoryResponseDTO toResponseDTO(Category category);

    List<CategoryResponseDTO> toResponseDTOList(List<Category> categories);

    // Actualización de entidad existente desde RequestDTO
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDTO(CategoryRequestDTO dto, @MappingTarget Category category);
}

package com.EnRenta_Back.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryResponseDTO {

    private Long id;
    private String name;
    private String description;
    private String imageUrl;
}

package com.EnRenta_Back.service;

import com.EnRenta_Back.dto.CategoryRequestDTO;
import com.EnRenta_Back.dto.CategoryResponseDTO;

import java.util.List;

public interface ICategoryService {

    List<CategoryResponseDTO> findAll();

    CategoryResponseDTO findById(Long id);

    CategoryResponseDTO save(CategoryRequestDTO request);

    CategoryResponseDTO update(Long id, CategoryRequestDTO request);

    void delete(Long id);
}

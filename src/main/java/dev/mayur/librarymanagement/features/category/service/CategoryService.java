package dev.mayur.librarymanagement.features.category.service;

import dev.mayur.librarymanagement.features.category.dto.CategoryRequestDTO;
import dev.mayur.librarymanagement.features.category.dto.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryRequestDTO request);
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(Long id);
    CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO request);
    void deleteCategory(Long id);
}

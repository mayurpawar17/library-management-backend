package dev.mayur.librarymanagement.core.mapper;

import dev.mayur.librarymanagement.features.category.dto.CategoryResponseDTO;
import dev.mayur.librarymanagement.features.category.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapper {

    public CategoryResponseDTO toResponse(Category category) {
        if (category == null) {
            return null;
        }
        return new CategoryResponseDTO(category.getId(), category.getName());
    }

    public List<CategoryResponseDTO> toResponseList(List<Category> categories) {
        if (categories == null) {
            return null;
        }
        return categories.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}

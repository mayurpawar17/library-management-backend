package dev.mayur.librarymanagement.features.book.dto;

import dev.mayur.librarymanagement.features.category.dto.CategoryResponseDTO;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookResponseDTO(
    Long id,
    String title,
    String author,
    BigDecimal price,
    String isbn,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    CategoryResponseDTO category
) {}

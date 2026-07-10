package dev.mayur.librarymanagement.features.book.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record BookRequestDTO(
    @NotBlank(message = "Title is required")
    String title,

    @NotBlank(message = "Author is required")
    String author,

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    BigDecimal price,

    String isbn,

    Long categoryId
) {}

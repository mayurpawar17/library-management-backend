package dev.mayur.librarymanagement.core.mapper;

import dev.mayur.librarymanagement.features.book.dto.BookResponseDTO;
import dev.mayur.librarymanagement.features.book.entity.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    private final CategoryMapper categoryMapper;

    public BookMapper(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    public BookResponseDTO toResponse(Book book) {
        if (book == null) {
            return null;
        }
        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn(),
                book.getCreatedAt(),
                book.getUpdatedAt(),
                categoryMapper.toResponse(book.getCategory())
        );
    }

    public List<BookResponseDTO> toResponseList(List<Book> books) {
        if (books == null) {
            return null;
        }
        return books.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}

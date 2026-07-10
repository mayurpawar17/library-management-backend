package dev.mayur.librarymanagement.features.book.service;

import dev.mayur.librarymanagement.features.book.dto.BookRequestDTO;
import dev.mayur.librarymanagement.features.book.dto.BookResponseDTO;
import org.springframework.data.domain.Page;

public interface BookService {
    BookResponseDTO getBookById(Long id);

    BookResponseDTO createBook(BookRequestDTO request);

    Page<BookResponseDTO> getAllBooks(int page, int size);

    BookResponseDTO updateBook(Long id, BookRequestDTO request);

    void deleteBook(Long id);

    void restoreBook(Long id);
}
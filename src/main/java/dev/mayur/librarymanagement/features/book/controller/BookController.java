package dev.mayur.librarymanagement.features.book.controller;

import dev.mayur.librarymanagement.core.dto.ApiPaginationResponse;
import dev.mayur.librarymanagement.core.dto.ApiResponse;
import dev.mayur.librarymanagement.core.dto.Pagination;
import dev.mayur.librarymanagement.features.book.dto.BookRequestDTO;
import dev.mayur.librarymanagement.features.book.dto.BookResponseDTO;
import dev.mayur.librarymanagement.features.book.service.BookServiceImpl;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookServiceImpl bookService;

    public BookController(BookServiceImpl bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookResponseDTO>> createBook(@Valid @RequestBody BookRequestDTO request) {
        BookResponseDTO data = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Book created successfully", data));
    }

    @GetMapping("/public")
    @Transactional
    public ResponseEntity<ApiPaginationResponse<List<BookResponseDTO>>> getAllBooks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        Page<BookResponseDTO> data = bookService.getAllBooks(page, size);

        Pagination<BookResponseDTO> pagination = new Pagination<>();
        pagination.setPage(data.getNumber());
        pagination.setSize(data.getSize());
        pagination.setTotalElements(data.getTotalElements());
        pagination.setTotalPages(data.getTotalPages());
        pagination.setLast(data.isLast());
        return ResponseEntity.status(HttpStatus.OK).body(ApiPaginationResponse.success("Books retrieved successfully", data.getContent(), pagination));
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> getBookById(@PathVariable Long id) {
        BookResponseDTO data = bookService.getBookById(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Book retrieved successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponseDTO>> updateBook(@PathVariable Long id, @RequestBody BookRequestDTO bookRequest) {
        BookResponseDTO data = bookService.updateBook(id, bookRequest);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Book updated successfully", data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Book Deleted Successfully", null));
    }

    @PutMapping("/{id}/restore")
    public ResponseEntity<ApiResponse<Void>> restoreBook(@PathVariable Long id) {
        bookService.restoreBook(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Book with ID " + id + " restored successfully!", null));
    }
}

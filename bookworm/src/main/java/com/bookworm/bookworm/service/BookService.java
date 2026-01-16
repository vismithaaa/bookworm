package com.bookworm.bookworm.service;

import com.bookworm.bookworm.entity.Book;
import java.util.List;
import org.springframework.data.domain.Page;

public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    List<Book> getBookByName(String name);

    void deleteBook(int id);

    // ✅ Pagination & Sorting
    Page<Book> getBooksWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction
    );
}

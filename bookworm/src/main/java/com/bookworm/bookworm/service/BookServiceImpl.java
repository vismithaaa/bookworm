package com.bookworm.bookworm.service;

import com.bookworm.bookworm.entity.Book;
import com.bookworm.bookworm.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        try {
            return bookRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error fetching books");
        }
    }

    @Override
    public Book addBook(Book book) {
        try {
            if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty");
            }

            if (book.getPrice() <= 0) {
                throw new IllegalArgumentException("Price must be greater than zero");
            }

            return bookRepository.save(book);

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error adding book");
        }
    }

    @Override
    public List<Book> getBookByName(String name) {
        try {
            return bookRepository.findByTitleContainingIgnoreCase(name);
        } catch (Exception e) {
            throw new RuntimeException("Error searching book");
        }
    }

    @Override
    public void deleteBook(int id) {
        try {
            if (!bookRepository.existsById(id)) {
                throw new IllegalArgumentException("Book not found with id: " + id);
            }

            bookRepository.deleteById(id);

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting book");
        }
    }

    // ✅ Pagination & Sorting
    @Override
    public Page<Book> getBooksWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        try {
            Sort sort = direction.equalsIgnoreCase("desc")
                    ? Sort.by(sortBy).descending()
                    : Sort.by(sortBy).ascending();

            Pageable pageable = PageRequest.of(page, size, sort);

            return bookRepository.findAll(pageable);

        } catch (Exception e) {
            throw new RuntimeException("Error while fetching paginated and sorted books");
        }
    }
}

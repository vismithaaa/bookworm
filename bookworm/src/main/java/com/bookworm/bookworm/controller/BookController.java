package com.bookworm.bookworm.controller;

import com.bookworm.bookworm.entity.Book;
import com.bookworm.bookworm.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/getAllBooks")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping("/addBook")
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping("/getBookByName")
    public List<Book> getBookByName(@RequestParam String name) {
        return bookService.getBookByName(name);
    }

    @DeleteMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable int id) {
        bookService.deleteBook(id);
        return "Book deleted successfully";
    }

    // ✅ Pagination & Sorting API
    @GetMapping("/getBooks")
    public Page<Book> getBooksWithPaginationAndSorting(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy,
            @RequestParam String direction
    ) {
        return bookService.getBooksWithPaginationAndSorting(
                page, size, sortBy, direction
        );
    }
}

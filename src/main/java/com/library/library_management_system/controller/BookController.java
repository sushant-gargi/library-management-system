package com.library.library_management_system.controller;

import com.library.library_management_system.entities.Book;
import com.library.library_management_system.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Create a new book
    @PostMapping
    public Book createBook(@RequestBody Book book,
                           @RequestParam Long authorId) {
        return bookService.createBook(book, authorId);
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // Update book title
    @PutMapping("/{id}")
    public void updateBook(@PathVariable Long id,
                           @RequestParam String title) {
        bookService.updateBookTitle(id, title);
    }

    // Delete book
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }

    // Find books by title
    @GetMapping("/search/title")
    public List<Book> findBooksByTitle(@RequestParam String title) {
        return bookService.findByTitle(title);
    }

    // Find books published after a date
    @GetMapping("/search/date")
    public List<Book> findBooksAfterDate(@RequestParam LocalDate date) {
        return bookService.findBooksAfterDate(date);
    }

    // Find all books by a specific author
    @GetMapping("/author/{authorId}")
    public List<Book> findBooksByAuthor(@PathVariable Long authorId) {
        return bookService.findBooksByAuthor(authorId);
    }
}


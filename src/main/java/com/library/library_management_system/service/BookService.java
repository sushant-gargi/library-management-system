package com.library.library_management_system.service;

import com.library.library_management_system.entities.Author;
import com.library.library_management_system.entities.Book;
import com.library.library_management_system.repositories.AuthorRepository;
import com.library.library_management_system.repositories.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    // Create book
    @Transactional
    public Book createBook(Book book, Long authorId) {
        Author author = authorRepository.findById(authorId).orElseThrow();
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    public Book getBookById(Long bookId) {
        return bookRepository.findById(bookId).orElseThrow();
    }

    // Update book title (dirty checking)
    @Transactional
    public void updateBookTitle(Long bookId, String newTitle) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        book.setTitle(newTitle);
    }

    // Delete book
    @Transactional
    public void deleteBook(Long bookId) {
        bookRepository.deleteById(bookId);
    }

    // Find books by title
    public List<Book> findByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Find books published after date
    public List<Book> findBooksAfterDate(LocalDate date) {
        return bookRepository.findByPublishedDateAfter(date);
    }

    // Find books by author
    public List<Book> findBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    // Extra (Week-3 concept demo)
    @Transactional
    public void removeBookFromAuthor(Long authorId, Long bookId) {
        Author author = authorRepository.findById(authorId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();
        author.getBooks().remove(book); // orphanRemoval
    }

    @Transactional
    public void testPersistenceContext(Long authorId) {
        Author a1 = authorRepository.findById(authorId).orElseThrow();
        Author a2 = authorRepository.findById(authorId).orElseThrow();
        System.out.println(a1 == a2);
    }
}

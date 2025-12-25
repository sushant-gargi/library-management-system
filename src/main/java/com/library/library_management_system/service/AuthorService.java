package com.library.library_management_system.service;

import com.library.library_management_system.entities.Author;
import com.library.library_management_system.repositories.AuthorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    // Create author
    @Transactional
    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }

    // Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Get author by ID
    public Author getAuthorById(Long authorId) {
        return authorRepository.findById(authorId).orElseThrow();
    }

    // Update author name (dirty checking)
    @Transactional
    public void updateAuthorName(Long authorId, String newName) {
        Author author = authorRepository.findById(authorId).orElseThrow();
        author.setName(newName);
    }

    // Delete author
    @Transactional
    public void deleteAuthor(Long authorId) {
        authorRepository.deleteById(authorId);
    }

    // Find author by name
    public List<Author> findByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }
}

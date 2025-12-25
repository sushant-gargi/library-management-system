package com.library.library_management_system.controller;


import com.library.library_management_system.entities.Author;
import com.library.library_management_system.service.AuthorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Create a new author
    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
        return authorService.createAuthor(author);
    }

    // Get all authors
    @GetMapping
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    // Get author by ID
    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id);
    }

    // Update author
    @PutMapping("/{id}")
    public void updateAuthor(@PathVariable Long id,
                             @RequestParam String name) {
        authorService.updateAuthorName(id, name);
    }

    // Delete author
    @DeleteMapping("/{id}")
    public void deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
    }

    // Find author by name
    @GetMapping("/search")
    public List<Author> findAuthorByName(@RequestParam String name) {
        return authorService.findByName(name);
    }
}

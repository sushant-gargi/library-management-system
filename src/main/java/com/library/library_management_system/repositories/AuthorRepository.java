package com.library.library_management_system.repositories;

import com.library.library_management_system.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Dynamic query method
    List<Author> findByNameContainingIgnoreCase(String name);
    @Query("select a from Author a")
    List<Author> findAllAuthors();
    @Query("select distinct a from Author a left join fetch a.books")
    List<Author> findAllAuthorsWithBooks();
}

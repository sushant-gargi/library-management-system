package com.library.library_management_system.repositories;

import com.library.library_management_system.dto.AuthorBookCount;
import com.library.library_management_system.dto.BookInfo;
import com.library.library_management_system.dto.IBookInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.library.library_management_system.entities.Book;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Find books published after a date
    List<Book> findByPublishedDateAfter(LocalDate date);

    // Find all books of a specific author
    List<Book> findByAuthorId(Long authorId);

    // Interface projection
    @Query("""
       select b.id as id,
              b.title as title,
              b.author.name as authorName
       from Book b
       """)
    List<IBookInfo> getAllBookInfo();

    // Class-based projection
    @Query("""
       select new com.library.library_management_system.dto.BookInfo(
           b.id, b.title
       )
       from Book b
       """)
    List<BookInfo> getAllBookInfoConcrete();

    // Aggregation + GROUP BY
    @Query("""
       select new com.library.library_management_system.dto.AuthorBookCount(
           b.author.name,
           count(b)
       )
       from Book b
       group by b.author.name
       order by count(b) desc
       """)
    List<AuthorBookCount> getAuthorBookCounts();

}

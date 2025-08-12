package com.library.api.repository;

import com.library.api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IBookRepository extends JpaRepository<Book, Long> {

    // Buscar libro por ISBN
    Optional<Book> findByIsbn(String isbn);

    // Buscar libros por autor
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Buscar libros por título
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Buscar libros por género
    List<Book> findByGenreIgnoreCase(String genre);

    // Buscar libros disponibles
    List<Book> findByAvailableTrue();

    // Buscar libros no disponibles
    List<Book> findByAvailableFalse();

    // Query personalizada para buscar por título o autor
    @Query("SELECT b FROM Book b WHERE " +
            "LOWER(b.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(b.author) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Book> findByTitleOrAuthor(@Param("searchTerm") String searchTerm);
}

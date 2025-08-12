package com.library.api.service;

import com.library.api.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {

    // Operaciones CRUD básicas
    List<Book> getAllBooks();

    Optional<Book> getBookById(Long id);

    Book saveBook(Book book);

    Book updateBook(Long id, Book bookRequest);

    boolean deleteBook(Long id);

    // Operaciones adicionales de búsqueda
    Optional<Book> getBookByIsbn(String isbn);

    List<Book> getBooksByAuthor(String author);

    List<Book> getBooksByTitle(String title);

    List<Book> getBooksByGenre(String genre);

    List<Book> getAvailableBooks();

    List<Book> getUnavailableBooks();

    List<Book> searchBooks(String searchTerm);

    // Operaciones de negocio
    Book markAsUnavailable(Long id);

    Book markAsAvailable(Long id);
}
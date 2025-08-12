package com.library.api.service;

import com.library.api.model.Book;
import com.library.api.repository.IBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private IBookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book saveBook(Book book) {
        // Verificar si ya existe un libro con el mismo ISBN
        if (book.getIsbn() != null && bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new RuntimeException("Ya existe un libro con el ISBN: " + book.getIsbn());
        }
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, Book bookRequest) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ID: " + id));

        // Verificar ISBN único al actualizar
        if (bookRequest.getIsbn() != null &&
                !bookRequest.getIsbn().equals(existingBook.getIsbn())) {
            Optional<Book> bookWithSameIsbn = bookRepository.findByIsbn(bookRequest.getIsbn());
            if (bookWithSameIsbn.isPresent()) {
                throw new RuntimeException("Ya existe un libro con el ISBN: " + bookRequest.getIsbn());
            }
        }

        // Actualizar campos
        existingBook.setTitle(bookRequest.getTitle());
        existingBook.setAuthor(bookRequest.getAuthor());
        existingBook.setIsbn(bookRequest.getIsbn());
        existingBook.setPublicationDate(bookRequest.getPublicationDate());
        existingBook.setPages(bookRequest.getPages());
        existingBook.setGenre(bookRequest.getGenre());
        existingBook.setAvailable(bookRequest.getAvailable());
        existingBook.setDescription(bookRequest.getDescription());

        return bookRepository.save(existingBook);
    }

    @Override
    public boolean deleteBook(Long id) {
        try {
            if (bookRepository.existsById(id)) {
                bookRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre);
    }

    @Override
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }

    @Override
    public List<Book> getUnavailableBooks() {
        return bookRepository.findByAvailableFalse();
    }

    @Override
    public List<Book> searchBooks(String searchTerm) {
        return bookRepository.findByTitleOrAuthor(searchTerm);
    }

    @Override
    public Book markAsUnavailable(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ID: " + id));

        book.setAvailable(false);
        return bookRepository.save(book);
    }

    @Override
    public Book markAsAvailable(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ID: " + id));

        book.setAvailable(true);
        return bookRepository.save(book);
    }
}
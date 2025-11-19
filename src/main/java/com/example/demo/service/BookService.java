package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Create a new book
     */
    public Book createBook(Book book) {
        // Check if ISBN already exists
        Optional<Book> existingBook = bookRepository.findByIsbn(book.getIsbn());
        if (existingBook.isPresent()) {
            throw new IllegalArgumentException("Book with ISBN " + book.getIsbn() + " already exists");
        }
        return bookRepository.save(book);
    }

    /**
     * Get all books
     */
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * Get book by ID
     */
    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
    }

    /**
     * Update an existing book
     */
    public Book updateBook(Long id, Book bookDetails) {
        Book book = getBookById(id);

        // Check if ISBN is being changed and if it already exists
        if (!book.getIsbn().equals(bookDetails.getIsbn())) {
            Optional<Book> existingBook = bookRepository.findByIsbn(bookDetails.getIsbn());
            if (existingBook.isPresent()) {
                throw new IllegalArgumentException("Book with ISBN " + bookDetails.getIsbn() + " already exists");
            }
        }

        book.setTitle(bookDetails.getTitle());
        book.setIsbn(bookDetails.getIsbn());
        book.setPrice(bookDetails.getPrice());
        book.setGenre(bookDetails.getGenre());
        book.setDescription(bookDetails.getDescription());
        book.setAuthor(bookDetails.getAuthor());

        return bookRepository.save(book);
    }

    /**
     * Delete book by ID
     */
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }

    /**
     * Find books by genre
     */
    @Transactional(readOnly = true)
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    /**
     * Find books by author ID
     */
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    /**
     * Search books by title
     */
    @Transactional(readOnly = true)
    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    /**
     * Get books by author ID using inner join
     */
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthorIdUsingJoin(Long authorId) {
        return bookRepository.findBooksByAuthorIdUsingJoin(authorId);
    }

    /**
     * Get all books with author details (using inner join)
     */
    @Transactional(readOnly = true)
    public List<Object[]> getAllBooksWithAuthorDetails() {
        return bookRepository.findAllBooksWithAuthorDetails();
    }

    /**
     * Search books by author name
     */
    @Transactional(readOnly = true)
    public List<Book> searchBooksByAuthorName(String authorName) {
        return bookRepository.findBooksByAuthorNameContaining(authorName);
    }

    /**
     * Find books by genre and price range
     */
    @Transactional(readOnly = true)
    public List<Book> findBooksByGenreAndPriceRange(String genre, Double minPrice, Double maxPrice) {
        return bookRepository.findBooksByGenreAndPriceRange(genre, minPrice, maxPrice);
    }
}

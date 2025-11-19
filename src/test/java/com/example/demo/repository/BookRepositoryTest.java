package com.example.demo.repository;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private BookRepository bookRepository;

    @Test
    public void testSaveBook() {
        // Given
        Author author = new Author("Test Author", "test@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book = new Book("Test Book", "ISBN-123", 29.99, "Fiction", "Description", author);

        // When
        Book savedBook = bookRepository.save(book);

        // Then
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Test Book");
        assertThat(savedBook.getIsbn()).isEqualTo("ISBN-123");
    }

    @Test
    public void testFindByIsbn() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book = new Book("Book Title", "ISBN-456", 25.99, "Fiction", "Desc", author);
        entityManager.persist(book);
        entityManager.flush();

        // When
        Optional<Book> found = bookRepository.findByIsbn("ISBN-456");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Book Title");
    }

    @Test
    public void testFindByGenre() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book1 = new Book("Fiction Book 1", "ISBN-1", 20.0, "Fiction", "Desc", author);
        Book book2 = new Book("Fiction Book 2", "ISBN-2", 25.0, "Fiction", "Desc", author);
        Book book3 = new Book("Horror Book", "ISBN-3", 30.0, "Horror", "Desc", author);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.flush();

        // When
        List<Book> fictionBooks = bookRepository.findByGenre("Fiction");

        // Then
        assertThat(fictionBooks).hasSize(2);
        assertThat(fictionBooks).extracting(Book::getGenre).containsOnly("Fiction");
    }

    @Test
    public void testFindByAuthorId() {
        // Given
        Author author1 = new Author("Author 1", "author1@email.com", "USA", "Bio");
        Author author2 = new Author("Author 2", "author2@email.com", "UK", "Bio");
        entityManager.persist(author1);
        entityManager.persist(author2);
        
        Book book1 = new Book("Book 1", "ISBN-1", 20.0, "Fiction", "Desc", author1);
        Book book2 = new Book("Book 2", "ISBN-2", 25.0, "Fiction", "Desc", author1);
        Book book3 = new Book("Book 3", "ISBN-3", 30.0, "Fiction", "Desc", author2);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.flush();

        // When
        List<Book> author1Books = bookRepository.findByAuthorId(author1.getId());

        // Then
        assertThat(author1Books).hasSize(2);
        assertThat(author1Books).extracting(Book::getAuthor).containsOnly(author1);
    }

    @Test
    public void testFindByTitleContainingIgnoreCase() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book1 = new Book("Harry Potter and the Stone", "ISBN-1", 20.0, "Fiction", "Desc", author);
        Book book2 = new Book("Harry Potter and the Chamber", "ISBN-2", 25.0, "Fiction", "Desc", author);
        Book book3 = new Book("Lord of the Rings", "ISBN-3", 30.0, "Fantasy", "Desc", author);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.flush();

        // When
        List<Book> results = bookRepository.findByTitleContainingIgnoreCase("harry");

        // Then
        assertThat(results).hasSize(2);
        assertThat(results).allMatch(book -> book.getTitle().toLowerCase().contains("harry"));
    }

    @Test
    public void testFindBooksByAuthorIdUsingJoin() {
        // Given
        Author author = new Author("Join Test Author", "join@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book1 = new Book("Book 1", "ISBN-1", 20.0, "Fiction", "Desc", author);
        Book book2 = new Book("Book 2", "ISBN-2", 25.0, "Fiction", "Desc", author);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.flush();

        // When
        List<Book> books = bookRepository.findBooksByAuthorIdUsingJoin(author.getId());

        // Then
        assertThat(books).hasSize(2);
        assertThat(books).extracting(Book::getAuthor).containsOnly(author);
    }

    @Test
    public void testFindBooksByGenreAndPriceRange() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book1 = new Book("Cheap Fiction", "ISBN-1", 15.0, "Fiction", "Desc", author);
        Book book2 = new Book("Mid Fiction", "ISBN-2", 25.0, "Fiction", "Desc", author);
        Book book3 = new Book("Expensive Fiction", "ISBN-3", 45.0, "Fiction", "Desc", author);
        Book book4 = new Book("Horror Book", "ISBN-4", 25.0, "Horror", "Desc", author);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.persist(book4);
        entityManager.flush();

        // When
        List<Book> results = bookRepository.findBooksByGenreAndPriceRange("Fiction", 20.0, 30.0);

        // Then
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("Mid Fiction");
    }

    @Test
    public void testFindBooksByAuthorNameContaining() {
        // Given
        Author author1 = new Author("Stephen King", "stephen@email.com", "USA", "Bio");
        Author author2 = new Author("John Doe", "john@email.com", "UK", "Bio");
        entityManager.persist(author1);
        entityManager.persist(author2);
        
        Book book1 = new Book("The Shining", "ISBN-1", 20.0, "Horror", "Desc", author1);
        Book book2 = new Book("It", "ISBN-2", 25.0, "Horror", "Desc", author1);
        Book book3 = new Book("Some Book", "ISBN-3", 30.0, "Fiction", "Desc", author2);
        
        entityManager.persist(book1);
        entityManager.persist(book2);
        entityManager.persist(book3);
        entityManager.flush();

        // When
        List<Book> results = bookRepository.findBooksByAuthorNameContaining("Stephen");

        // Then
        assertThat(results).hasSize(2);
        assertThat(results).allMatch(book -> book.getAuthor().getName().contains("Stephen"));
    }

    @Test
    public void testUpdateBook() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book = new Book("Original Title", "ISBN-123", 20.0, "Fiction", "Desc", author);
        entityManager.persist(book);
        entityManager.flush();

        // When
        book.setTitle("Updated Title");
        book.setPrice(35.99);
        Book updated = bookRepository.save(book);

        // Then
        assertThat(updated.getTitle()).isEqualTo("Updated Title");
        assertThat(updated.getPrice()).isEqualTo(35.99);
    }

    @Test
    public void testDeleteBook() {
        // Given
        Author author = new Author("Author", "author@email.com", "USA", "Bio");
        entityManager.persist(author);
        
        Book book = new Book("To Delete", "ISBN-DELETE", 20.0, "Fiction", "Desc", author);
        entityManager.persist(book);
        entityManager.flush();
        Long bookId = book.getId();

        // When
        bookRepository.deleteById(bookId);

        // Then
        Optional<Book> deleted = bookRepository.findById(bookId);
        assertThat(deleted).isEmpty();
    }
}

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
public class AuthorRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    public void testSaveAuthor() {
        // Given
        Author author = new Author("Test Author", "test@email.com", "USA", "Test biography");

        // When
        Author savedAuthor = authorRepository.save(author);

        // Then
        assertThat(savedAuthor.getId()).isNotNull();
        assertThat(savedAuthor.getName()).isEqualTo("Test Author");
        assertThat(savedAuthor.getEmail()).isEqualTo("test@email.com");
    }

    @Test
    public void testFindByEmail() {
        // Given
        Author author = new Author("John Doe", "john@email.com", "Canada", "Author bio");
        entityManager.persist(author);
        entityManager.flush();

        // When
        Optional<Author> found = authorRepository.findByEmail("john@email.com");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void testFindByCountry() {
        // Given
        Author author1 = new Author("Author 1", "author1@email.com", "USA", "Bio 1");
        Author author2 = new Author("Author 2", "author2@email.com", "USA", "Bio 2");
        Author author3 = new Author("Author 3", "author3@email.com", "UK", "Bio 3");
        
        entityManager.persist(author1);
        entityManager.persist(author2);
        entityManager.persist(author3);
        entityManager.flush();

        // When
        List<Author> usaAuthors = authorRepository.findByCountry("USA");

        // Then
        assertThat(usaAuthors).hasSize(2);
        assertThat(usaAuthors).extracting(Author::getCountry).containsOnly("USA");
    }

    @Test
    public void testFindByNameContainingIgnoreCase() {
        // Given
        Author author1 = new Author("Stephen King", "stephen@email.com", "USA", "Bio");
        Author author2 = new Author("King Arthur", "arthur@email.com", "UK", "Bio");
        Author author3 = new Author("John Doe", "john@email.com", "Canada", "Bio");
        
        entityManager.persist(author1);
        entityManager.persist(author2);
        entityManager.persist(author3);
        entityManager.flush();

        // When
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("king");

        // Then
        assertThat(results).hasSize(2);
        assertThat(results).extracting(Author::getName)
            .containsExactlyInAnyOrder("Stephen King", "King Arthur");
    }

    @Test
    public void testFindAuthorsWithBooks() {
        // Given
        Author author1 = new Author("Author With Books", "author1@email.com", "USA", "Bio");
        Author author2 = new Author("Author Without Books", "author2@email.com", "UK", "Bio");
        
        entityManager.persist(author1);
        entityManager.persist(author2);
        
        Book book = new Book("Test Book", "ISBN-123", 29.99, "Fiction", "Description", author1);
        entityManager.persist(book);
        entityManager.flush();

        // When
        List<Author> authorsWithBooks = authorRepository.findAuthorsWithBooks();

        // Then
        assertThat(authorsWithBooks).hasSize(1);
        assertThat(authorsWithBooks.get(0).getName()).isEqualTo("Author With Books");
    }

    @Test
    public void testFindAllAuthors() {
        // Given
        Author author1 = new Author("Author 1", "email1@test.com", "USA", "Bio 1");
        Author author2 = new Author("Author 2", "email2@test.com", "UK", "Bio 2");
        
        entityManager.persist(author1);
        entityManager.persist(author2);
        entityManager.flush();

        // When
        List<Author> authors = authorRepository.findAll();

        // Then
        assertThat(authors).hasSize(2);
    }

    @Test
    public void testUpdateAuthor() {
        // Given
        Author author = new Author("Original Name", "original@email.com", "USA", "Original bio");
        entityManager.persist(author);
        entityManager.flush();

        // When
        author.setName("Updated Name");
        author.setCountry("Canada");
        Author updated = authorRepository.save(author);

        // Then
        assertThat(updated.getName()).isEqualTo("Updated Name");
        assertThat(updated.getCountry()).isEqualTo("Canada");
    }

    @Test
    public void testDeleteAuthor() {
        // Given
        Author author = new Author("To Delete", "delete@email.com", "USA", "Bio");
        entityManager.persist(author);
        entityManager.flush();
        Long authorId = author.getId();

        // When
        authorRepository.deleteById(authorId);

        // Then
        Optional<Author> deleted = authorRepository.findById(authorId);
        assertThat(deleted).isEmpty();
    }
}

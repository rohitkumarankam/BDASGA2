package com.example.demo.service;

import com.example.demo.entity.Author;
import com.example.demo.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /**
     * Create a new author
     */
    public Author createAuthor(Author author) {
        // Check if email already exists
        Optional<Author> existingAuthor = authorRepository.findByEmail(author.getEmail());
        if (existingAuthor.isPresent()) {
            throw new IllegalArgumentException("Author with email " + author.getEmail() + " already exists");
        }
        return authorRepository.save(author);
    }

    /**
     * Get all authors
     */
    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    /**
     * Get author by ID
     */
    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + id));
    }

    /**
     * Update an existing author
     */
    public Author updateAuthor(Long id, Author authorDetails) {
        Author author = getAuthorById(id);
        
        // Check if email is being changed and if it already exists
        if (!author.getEmail().equals(authorDetails.getEmail())) {
            Optional<Author> existingAuthor = authorRepository.findByEmail(authorDetails.getEmail());
            if (existingAuthor.isPresent()) {
                throw new IllegalArgumentException("Author with email " + authorDetails.getEmail() + " already exists");
            }
        }

        author.setName(authorDetails.getName());
        author.setEmail(authorDetails.getEmail());
        author.setCountry(authorDetails.getCountry());
        author.setBiography(authorDetails.getBiography());

        return authorRepository.save(author);
    }

    /**
     * Delete author by ID
     */
    public void deleteAuthor(Long id) {
        Author author = getAuthorById(id);
        authorRepository.delete(author);
    }

    /**
     * Find authors by country
     */
    @Transactional(readOnly = true)
    public List<Author> getAuthorsByCountry(String country) {
        return authorRepository.findByCountry(country);
    }

    /**
     * Search authors by name
     */
    @Transactional(readOnly = true)
    public List<Author> searchAuthorsByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    /**
     * Get authors with books (using inner join)
     */
    @Transactional(readOnly = true)
    public List<Author> getAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    /**
     * Get authors with book count
     */
    @Transactional(readOnly = true)
    public List<Object[]> getAuthorsWithBookCount() {
        return authorRepository.findAuthorsWithBookCount();
    }
}

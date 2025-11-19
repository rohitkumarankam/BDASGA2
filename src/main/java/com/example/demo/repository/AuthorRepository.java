package com.example.demo.repository;

import com.example.demo.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find author by email
     */
    Optional<Author> findByEmail(String email);

    /**
     * Find authors by country
     */
    List<Author> findByCountry(String country);

    /**
     * Find authors whose name contains the search term (case-insensitive)
     */
    List<Author> findByNameContainingIgnoreCase(String name);

    /**
     * Custom query to find authors with their books count
     * This demonstrates an inner join between Author and Book
     */
    @Query("SELECT a FROM Author a JOIN a.books b GROUP BY a.id HAVING COUNT(b) > 0")
    List<Author> findAuthorsWithBooks();

    /**
     * Custom query to get author details along with book count
     */
    @Query("SELECT a, COUNT(b) FROM Author a LEFT JOIN a.books b GROUP BY a.id")
    List<Object[]> findAuthorsWithBookCount();

    /**
     * Find authors by country ordered by name
     */
    List<Author> findByCountryOrderByNameAsc(String country);
}

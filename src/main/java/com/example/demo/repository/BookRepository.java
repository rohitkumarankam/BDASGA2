package com.example.demo.repository;

import com.example.demo.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Find book by ISBN
     */
    Optional<Book> findByIsbn(String isbn);

    /**
     * Find books by genre
     */
    List<Book> findByGenre(String genre);

    /**
     * Find books by author ID
     */
    List<Book> findByAuthorId(Long authorId);

    /**
     * Find books whose title contains the search term (case-insensitive)
     */
    List<Book> findByTitleContainingIgnoreCase(String title);

    /**
     * Custom query to perform inner join between Book and Author
     * Returns books with their author information
     */
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.id = :authorId")
    List<Book> findBooksByAuthorIdUsingJoin(@Param("authorId") Long authorId);

    /**
     * Custom query to get book details along with author name
     * This demonstrates the inner join relationship
     */
    @Query("SELECT b.id, b.title, b.isbn, b.price, b.genre, a.name, a.email " +
           "FROM Book b INNER JOIN b.author a")
    List<Object[]> findAllBooksWithAuthorDetails();

    /**
     * Find books by genre and price range
     */
    @Query("SELECT b FROM Book b WHERE b.genre = :genre AND b.price BETWEEN :minPrice AND :maxPrice")
    List<Book> findBooksByGenreAndPriceRange(
            @Param("genre") String genre,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice);

    /**
     * Custom query to find books with author name containing search term
     */
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%'))")
    List<Book> findBooksByAuthorNameContaining(@Param("authorName") String authorName);
}

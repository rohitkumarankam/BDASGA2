package com.example.demo.service;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Author testAuthor;
    private Book testBook;

    @BeforeEach
    public void setUp() {
        testAuthor = new Author("Test Author", "test@email.com", "USA", "Biography");
        testAuthor.setId(1L);
        
        testBook = new Book("Test Book", "ISBN-123", 29.99, "Fiction", "Test description", testAuthor);
        testBook.setId(1L);
    }

    @Test
    public void testCreateBook_Success() {
        // Given
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        // When
        Book created = bookService.createBook(testBook);

        // Then
        assertThat(created).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Test Book");
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    public void testCreateBook_IsbnAlreadyExists() {
        // Given
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.of(testBook));

        // When & Then
        assertThatThrownBy(() -> bookService.createBook(testBook))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
        
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    public void testGetAllBooks() {
        // Given
        List<Book> books = Arrays.asList(
            new Book("Book 1", "ISBN-1", 20.0, "Fiction", "Desc 1", testAuthor),
            new Book("Book 2", "ISBN-2", 25.0, "Horror", "Desc 2", testAuthor)
        );
        when(bookRepository.findAll()).thenReturn(books);

        // When
        List<Book> result = bookService.getAllBooks();

        // Then
        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    public void testGetBookById_Found() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        // When
        Book found = bookService.getBookById(1L);

        // Then
        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(1L);
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    public void testGetBookById_NotFound() {
        // Given
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> bookService.getBookById(999L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("not found");
    }

    @Test
    public void testUpdateBook_Success() {
        // Given
        Book updatedDetails = new Book("Updated Title", "ISBN-123", 35.99, "Horror", "Updated desc", testAuthor);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        // When
        Book updated = bookService.updateBook(1L, updatedDetails);

        // Then
        assertThat(updated).isNotNull();
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    public void testUpdateBook_IsbnConflict() {
        // Given
        Book existingBook = new Book("Other Book", "ISBN-456", 20.0, "Fiction", "Desc", testAuthor);
        existingBook.setId(2L);
        
        Book updatedDetails = new Book("Updated Title", "ISBN-456", 35.99, "Horror", "Desc", testAuthor);
        
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookRepository.findByIsbn("ISBN-456")).thenReturn(Optional.of(existingBook));

        // When & Then
        assertThatThrownBy(() -> bookService.updateBook(1L, updatedDetails))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
        
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    public void testDeleteBook() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        doNothing().when(bookRepository).delete(any(Book.class));

        // When
        bookService.deleteBook(1L);

        // Then
        verify(bookRepository, times(1)).delete(testBook);
    }

    @Test
    public void testGetBooksByGenre() {
        // Given
        List<Book> fictionBooks = Arrays.asList(testBook);
        when(bookRepository.findByGenre("Fiction")).thenReturn(fictionBooks);

        // When
        List<Book> result = bookService.getBooksByGenre("Fiction");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getGenre()).isEqualTo("Fiction");
        verify(bookRepository, times(1)).findByGenre("Fiction");
    }

    @Test
    public void testGetBooksByAuthorId() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findByAuthorId(1L)).thenReturn(books);

        // When
        List<Book> result = bookService.getBooksByAuthorId(1L);

        // Then
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findByAuthorId(1L);
    }

    @Test
    public void testSearchBooksByTitle() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findByTitleContainingIgnoreCase("test")).thenReturn(books);

        // When
        List<Book> result = bookService.searchBooksByTitle("test");

        // Then
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findByTitleContainingIgnoreCase("test");
    }

    @Test
    public void testGetBooksByAuthorIdUsingJoin() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findBooksByAuthorIdUsingJoin(1L)).thenReturn(books);

        // When
        List<Book> result = bookService.getBooksByAuthorIdUsingJoin(1L);

        // Then
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findBooksByAuthorIdUsingJoin(1L);
    }

    @Test
    public void testSearchBooksByAuthorName() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findBooksByAuthorNameContaining("Test")).thenReturn(books);

        // When
        List<Book> result = bookService.searchBooksByAuthorName("Test");

        // Then
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findBooksByAuthorNameContaining("Test");
    }

    @Test
    public void testFindBooksByGenreAndPriceRange() {
        // Given
        List<Book> books = Arrays.asList(testBook);
        when(bookRepository.findBooksByGenreAndPriceRange("Fiction", 20.0, 40.0))
            .thenReturn(books);

        // When
        List<Book> result = bookService.findBooksByGenreAndPriceRange("Fiction", 20.0, 40.0);

        // Then
        assertThat(result).hasSize(1);
        verify(bookRepository, times(1))
            .findBooksByGenreAndPriceRange("Fiction", 20.0, 40.0);
    }
}

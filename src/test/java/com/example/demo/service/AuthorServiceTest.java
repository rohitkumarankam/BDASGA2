package com.example.demo.service;

import com.example.demo.entity.Author;
import com.example.demo.repository.AuthorRepository;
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
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author testAuthor;

    @BeforeEach
    public void setUp() {
        testAuthor = new Author("Test Author", "test@email.com", "USA", "Test biography");
        testAuthor.setId(1L);
    }

    @Test
    public void testCreateAuthor_Success() {
        // Given
        when(authorRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(testAuthor);

        // When
        Author created = authorService.createAuthor(testAuthor);

        // Then
        assertThat(created).isNotNull();
        assertThat(created.getName()).isEqualTo("Test Author");
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    public void testCreateAuthor_EmailAlreadyExists() {
        // Given
        when(authorRepository.findByEmail(anyString())).thenReturn(Optional.of(testAuthor));

        // When & Then
        assertThatThrownBy(() -> authorService.createAuthor(testAuthor))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
        
        verify(authorRepository, never()).save(any(Author.class));
    }

    @Test
    public void testGetAllAuthors() {
        // Given
        List<Author> authors = Arrays.asList(
            new Author("Author 1", "email1@test.com", "USA", "Bio 1"),
            new Author("Author 2", "email2@test.com", "UK", "Bio 2")
        );
        when(authorRepository.findAll()).thenReturn(authors);

        // When
        List<Author> result = authorService.getAllAuthors();

        // Then
        assertThat(result).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    public void testGetAuthorById_Found() {
        // Given
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));

        // When
        Author found = authorService.getAuthorById(1L);

        // Then
        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(1L);
        verify(authorRepository, times(1)).findById(1L);
    }

    @Test
    public void testGetAuthorById_NotFound() {
        // Given
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> authorService.getAuthorById(999L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("not found");
    }

    @Test
    public void testUpdateAuthor_Success() {
        // Given
        Author updatedDetails = new Author("Updated Name", "test@email.com", "Canada", "Updated bio");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(authorRepository.save(any(Author.class))).thenReturn(testAuthor);

        // When
        Author updated = authorService.updateAuthor(1L, updatedDetails);

        // Then
        assertThat(updated).isNotNull();
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    public void testUpdateAuthor_EmailConflict() {
        // Given
        Author existingAuthor = new Author("Other Author", "other@email.com", "UK", "Bio");
        existingAuthor.setId(2L);
        
        Author updatedDetails = new Author("Updated Name", "other@email.com", "Canada", "Bio");
        
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(authorRepository.findByEmail("other@email.com")).thenReturn(Optional.of(existingAuthor));

        // When & Then
        assertThatThrownBy(() -> authorService.updateAuthor(1L, updatedDetails))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
        
        verify(authorRepository, never()).save(any(Author.class));
    }

    @Test
    public void testDeleteAuthor() {
        // Given
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));
        doNothing().when(authorRepository).delete(any(Author.class));

        // When
        authorService.deleteAuthor(1L);

        // Then
        verify(authorRepository, times(1)).delete(testAuthor);
    }

    @Test
    public void testGetAuthorsByCountry() {
        // Given
        List<Author> usaAuthors = Arrays.asList(testAuthor);
        when(authorRepository.findByCountry("USA")).thenReturn(usaAuthors);

        // When
        List<Author> result = authorService.getAuthorsByCountry("USA");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCountry()).isEqualTo("USA");
        verify(authorRepository, times(1)).findByCountry("USA");
    }

    @Test
    public void testSearchAuthorsByName() {
        // Given
        List<Author> authors = Arrays.asList(testAuthor);
        when(authorRepository.findByNameContainingIgnoreCase("test")).thenReturn(authors);

        // When
        List<Author> result = authorService.searchAuthorsByName("test");

        // Then
        assertThat(result).hasSize(1);
        verify(authorRepository, times(1)).findByNameContainingIgnoreCase("test");
    }

    @Test
    public void testGetAuthorsWithBooks() {
        // Given
        List<Author> authors = Arrays.asList(testAuthor);
        when(authorRepository.findAuthorsWithBooks()).thenReturn(authors);

        // When
        List<Author> result = authorService.getAuthorsWithBooks();

        // Then
        assertThat(result).hasSize(1);
        verify(authorRepository, times(1)).findAuthorsWithBooks();
    }
}

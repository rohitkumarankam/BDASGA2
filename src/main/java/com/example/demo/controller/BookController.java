package com.example.demo.controller;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.service.AuthorService;
import com.example.demo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /**
     * Display list of all books
     */
    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books/list";
    }

    /**
     * Display form for creating a new book
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authors);
        return "books/create";
    }

    /**
     * Handle create book form submission
     */
    @PostMapping
    public String createBook(@Valid @ModelAttribute("book") Book book,
                            BindingResult bindingResult,
                            @RequestParam("authorId") Long authorId,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("authors", authors);
            return "books/create";
        }

        try {
            Author author = authorService.getAuthorById(authorId);
            book.setAuthor(author);
            bookService.createBook(book);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Book created successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("isbn", "error.book", e.getMessage());
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("authors", authors);
            return "books/create";
        }
    }

    /**
     * Display form for editing an existing book
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id);
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("book", book);
            model.addAttribute("authors", authors);
            return "books/edit";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }

    /**
     * Handle update book form submission
     */
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable Long id,
                            @Valid @ModelAttribute("book") Book book,
                            BindingResult bindingResult,
                            @RequestParam("authorId") Long authorId,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            book.setId(id);
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("authors", authors);
            return "books/edit";
        }

        try {
            Author author = authorService.getAuthorById(authorId);
            book.setAuthor(author);
            bookService.updateBook(id, book);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Book updated successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("isbn", "error.book", e.getMessage());
            book.setId(id);
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("authors", authors);
            return "books/edit";
        }
    }

    /**
     * Display book details
     */
    @GetMapping("/{id}")
    public String viewBook(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id);
            model.addAttribute("book", book);
            return "books/view";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }

    /**
     * Delete a book
     */
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Book deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Error deleting book: " + e.getMessage());
        }
        return "redirect:/books";
    }

    /**
     * Search books by title
     */
    @GetMapping("/search")
    public String searchBooks(@RequestParam(required = false) String title, Model model) {
        List<Book> books;
        if (title != null && !title.trim().isEmpty()) {
            books = bookService.searchBooksByTitle(title);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        model.addAttribute("searchTitle", title);
        return "books/list";
    }

    /**
     * Display books by genre
     */
    @GetMapping("/genre/{genre}")
    public String listBooksByGenre(@PathVariable String genre, Model model) {
        List<Book> books = bookService.getBooksByGenre(genre);
        model.addAttribute("books", books);
        model.addAttribute("selectedGenre", genre);
        return "books/list";
    }

    /**
     * Display books by author ID (using inner join)
     */
    @GetMapping("/author/{authorId}")
    public String listBooksByAuthor(@PathVariable Long authorId, Model model, RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(authorId);
            List<Book> books = bookService.getBooksByAuthorIdUsingJoin(authorId);
            model.addAttribute("books", books);
            model.addAttribute("selectedAuthor", author);
            return "books/list";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books";
        }
    }
}

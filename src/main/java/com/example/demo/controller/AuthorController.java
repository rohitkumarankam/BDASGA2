package com.example.demo.controller;

import com.example.demo.entity.Author;
import com.example.demo.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * Display list of all authors
     */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        return "authors/list";
    }

    /**
     * Display form for creating a new author
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        return "authors/create";
    }

    /**
     * Handle create author form submission
     */
    @PostMapping
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "authors/create";
        }

        try {
            authorService.createAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Author created successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("email", "error.author", e.getMessage());
            return "authors/create";
        }
    }

    /**
     * Display form for editing an existing author
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            return "authors/edit";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }

    /**
     * Handle update author form submission
     */
    @PostMapping("/edit/{id}")
    public String updateAuthor(@PathVariable Long id,
                              @Valid @ModelAttribute("author") Author author,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            author.setId(id);
            return "authors/edit";
        }

        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Author updated successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("email", "error.author", e.getMessage());
            author.setId(id);
            return "authors/edit";
        }
    }

    /**
     * Display author details with their books
     */
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            return "authors/view";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors";
        }
    }

    /**
     * Delete an author
     */
    @PostMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            authorService.deleteAuthor(id);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Author deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Cannot delete author. They may have associated books.");
        }
        return "redirect:/authors";
    }

    /**
     * Search authors by name
     */
    @GetMapping("/search")
    public String searchAuthors(@RequestParam(required = false) String name, Model model) {
        List<Author> authors;
        if (name != null && !name.trim().isEmpty()) {
            authors = authorService.searchAuthorsByName(name);
        } else {
            authors = authorService.getAllAuthors();
        }
        model.addAttribute("authors", authors);
        model.addAttribute("searchName", name);
        return "authors/list";
    }

    /**
     * Display authors with their books (using inner join)
     */
    @GetMapping("/with-books")
    public String listAuthorsWithBooks(Model model) {
        List<Author> authors = authorService.getAuthorsWithBooks();
        model.addAttribute("authors", authors);
        model.addAttribute("withBooksOnly", true);
        return "authors/list";
    }
}

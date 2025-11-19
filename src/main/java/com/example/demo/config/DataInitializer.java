package com.example.demo.config;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Autowired
    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (authorRepository.count() > 0) {
            System.out.println("Database already contains data. Skipping initialization.");
            return;
        }

        System.out.println("Initializing database with sample data...");

        // Create 10 Authors
        Author author1 = new Author("J.K. Rowling", "jk.rowling@email.com", "United Kingdom", 
            "British author, best known for the Harry Potter series.");
        
        Author author2 = new Author("George R.R. Martin", "george.martin@email.com", "United States", 
            "American novelist and short story writer, known for A Song of Ice and Fire.");
        
        Author author3 = new Author("Stephen King", "stephen.king@email.com", "United States", 
            "American author of horror, supernatural fiction, suspense, and fantasy novels.");
        
        Author author4 = new Author("Agatha Christie", "agatha.christie@email.com", "United Kingdom", 
            "English writer known for her detective novels and short story collections.");
        
        Author author5 = new Author("J.R.R. Tolkien", "jrr.tolkien@email.com", "United Kingdom", 
            "English writer, poet, and academic, best known for The Lord of the Rings.");
        
        Author author6 = new Author("Dan Brown", "dan.brown@email.com", "United States", 
            "American author best known for his thriller novels including The Da Vinci Code.");
        
        Author author7 = new Author("Paulo Coelho", "paulo.coelho@email.com", "Brazil", 
            "Brazilian lyricist and novelist, best known for The Alchemist.");
        
        Author author8 = new Author("Ernest Hemingway", "ernest.hemingway@email.com", "United States", 
            "American novelist, short-story writer, and journalist.");
        
        Author author9 = new Author("Jane Austen", "jane.austen@email.com", "United Kingdom", 
            "English novelist known primarily for her six major novels.");
        
        Author author10 = new Author("Gabriel García Márquez", "gabriel.marquez@email.com", "Colombia", 
            "Colombian novelist, short-story writer, and journalist.");

        // Save all authors
        List<Author> authors = Arrays.asList(author1, author2, author3, author4, author5, 
                                             author6, author7, author8, author9, author10);
        authorRepository.saveAll(authors);
        System.out.println("Created 10 authors");

        // Create Books for each author
        // Books for J.K. Rowling
        Book book1 = new Book("Harry Potter and the Philosopher's Stone", "978-0-7475-3269-9", 
            29.99, "Fantasy", "The first book in the Harry Potter series.", author1);
        
        Book book2 = new Book("Harry Potter and the Chamber of Secrets", "978-0-7475-3849-3", 
            32.99, "Fantasy", "The second book in the Harry Potter series.", author1);

        // Books for George R.R. Martin
        Book book3 = new Book("A Game of Thrones", "978-0-553-10354-0", 
            35.99, "Fantasy", "The first novel in A Song of Ice and Fire series.", author2);
        
        Book book4 = new Book("A Clash of Kings", "978-0-553-10803-3", 
            37.99, "Fantasy", "The second novel in A Song of Ice and Fire series.", author2);

        // Books for Stephen King
        Book book5 = new Book("The Shining", "978-0-385-12167-5", 
            28.99, "Horror", "A family heads to an isolated hotel for the winter.", author3);
        
        Book book6 = new Book("It", "978-0-670-81302-8", 
            39.99, "Horror", "Seven young outcasts battle an evil entity.", author3);

        // Books for Agatha Christie
        Book book7 = new Book("Murder on the Orient Express", "978-0-00-711932-1", 
            24.99, "Mystery", "A classic detective novel featuring Hercule Poirot.", author4);
        
        Book book8 = new Book("And Then There Were None", "978-0-06-207348-4", 
            22.99, "Mystery", "Ten strangers are lured to an isolated island.", author4);

        // Books for J.R.R. Tolkien
        Book book9 = new Book("The Fellowship of the Ring", "978-0-618-57498-0", 
            34.99, "Fantasy", "The first volume of The Lord of the Rings.", author5);
        
        Book book10 = new Book("The Hobbit", "978-0-618-26030-1", 
            27.99, "Fantasy", "A hobbit's unexpected journey.", author5);

        // Books for Dan Brown
        Book book11 = new Book("The Da Vinci Code", "978-0-385-50420-1", 
            29.99, "Thriller", "A murder inside the Louvre leads to a sinister plot.", author6);
        
        Book book12 = new Book("Angels & Demons", "978-0-671-02735-2", 
            28.99, "Thriller", "A scientist is murdered and a mysterious symbol is found.", author6);

        // Books for Paulo Coelho
        Book book13 = new Book("The Alchemist", "978-0-06-112241-5", 
            19.99, "Fiction", "A young Andalusian shepherd's journey to Egypt.", author7);
        
        Book book14 = new Book("Brida", "978-0-06-157234-9", 
            22.99, "Fiction", "A young Irish girl's quest for knowledge.", author7);

        // Books for Ernest Hemingway
        Book book15 = new Book("The Old Man and the Sea", "978-0-684-80122-3", 
            18.99, "Fiction", "An aging Cuban fisherman's struggle with a giant marlin.", author8);
        
        Book book16 = new Book("A Farewell to Arms", "978-0-684-80146-9", 
            24.99, "Fiction", "An American ambulance driver on the Italian front.", author8);

        // Books for Jane Austen
        Book book17 = new Book("Pride and Prejudice", "978-0-14-143951-8", 
            16.99, "Romance", "A romantic novel of manners.", author9);
        
        Book book18 = new Book("Sense and Sensibility", "978-0-14-143966-2", 
            17.99, "Romance", "The story of the Dashwood sisters.", author9);

        // Books for Gabriel García Márquez
        Book book19 = new Book("One Hundred Years of Solitude", "978-0-06-088328-7", 
            32.99, "Fiction", "The multi-generational story of the Buendía family.", author10);
        
        Book book20 = new Book("Love in the Time of Cholera", "978-0-307-38973-7", 
            26.99, "Fiction", "A love story spanning fifty years.", author10);

        // Save all books
        List<Book> books = Arrays.asList(book1, book2, book3, book4, book5, book6, book7, 
                                        book8, book9, book10, book11, book12, book13, book14, 
                                        book15, book16, book17, book18, book19, book20);
        bookRepository.saveAll(books);
        System.out.println("Created 20 books (2 per author)");

        System.out.println("Database initialization completed successfully!");
        System.out.println("Total Authors: " + authorRepository.count());
        System.out.println("Total Books: " + bookRepository.count());
    }
}

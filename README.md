# Book Management System - Spring Boot Application

## Project Overview

This is a comprehensive Spring Boot application that manages information about **Books** and **Authors**. The application demonstrates a complete implementation of CRUD operations (Create, Read, Update) with proper entity relationships, custom queries including inner joins, and a user-friendly web interface using JSP pages.

## Entities

### 1. Author Entity
- **Attributes:**
  - `id` (Long) - Primary Key, Auto-generated
  - `name` (String) - Author's full name (2-100 characters, required)
  - `email` (String) - Unique email address (required, validated)
  - `country` (String) - Author's country
  - `biography` (String) - Author's biography (max 500 characters)

### 2. Book Entity
- **Attributes:**
  - `id` (Long) - Primary Key, Auto-generated
  - `title` (String) - Book title (2-200 characters, required)
  - `isbn` (String) - Unique ISBN number (required)
  - `price` (Double) - Book price (must be positive, required)
  - `genre` (String) - Book genre (required)
  - `description` (String) - Book description (max 1000 characters)
  - `author` (Author) - Foreign Key reference to Author entity

### Entity Relationship
- **One-to-Many**: One Author can have multiple Books
- **Many-to-One**: Each Book belongs to one Author
- Bidirectional relationship with cascade operations
- Orphan removal enabled for books

## Technology Stack

- **Backend:** Spring Boot 3.5.7
- **Java Version:** 17
- **Database:** H2 (In-memory)
- **ORM:** Spring Data JPA / Hibernate
- **View Layer:** JSP with JSTL
- **CSS:** Custom responsive design
- **Testing:** JUnit 5, Mockito, AssertJ
- **Build Tool:** Maven

## Project Structure

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── AuthorController.java
│   │   │   │   └── BookController.java
│   │   │   ├── entity/
│   │   │   │   ├── Author.java
│   │   │   │   └── Book.java
│   │   │   ├── repository/
│   │   │   │   ├── AuthorRepository.java
│   │   │   │   └── BookRepository.java
│   │   │   ├── service/
│   │   │   │   ├── AuthorService.java
│   │   │   │   └── BookService.java
│   │   │   └── DemoApplication.java
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   └── static/css/style.css
│   │   └── webapp/WEB-INF/jsp/
│   │       ├── home.jsp
│   │       ├── authors/
│   │       │   ├── list.jsp
│   │       │   ├── create.jsp
│   │       │   ├── edit.jsp
│   │       │   └── view.jsp
│   │       └── books/
│   │           ├── list.jsp
│   │           ├── create.jsp
│   │           ├── edit.jsp
│   │           └── view.jsp
│   └── test/
│       └── java/com/example/demo/
│           ├── repository/
│           │   ├── AuthorRepositoryTest.java
│           │   └── BookRepositoryTest.java
│           └── service/
│               ├── AuthorServiceTest.java
│               └── BookServiceTest.java
└── pom.xml
```

## Implementation Details

### 1. Entity Layer

**Author.java:**
- JPA annotations: `@Entity`, `@Table`, `@Id`, `@GeneratedValue`
- Validation annotations: `@NotBlank`, `@Email`, `@Size`
- One-to-Many relationship with Book using `@OneToMany(mappedBy = "author")`
- Cascade operations: `CascadeType.ALL`
- Orphan removal enabled

**Book.java:**
- JPA annotations for entity mapping
- Validation annotations for data integrity
- Many-to-One relationship with Author using `@ManyToOne` and `@JoinColumn`
- Lazy fetching strategy for performance

### 2. Repository Layer

**AuthorRepository.java:**
- Extends `JpaRepository<Author, Long>`
- Custom query methods:
  - `findByEmail()` - Find author by email
  - `findByCountry()` - Filter authors by country
  - `findByNameContainingIgnoreCase()` - Search by name
  - `findAuthorsWithBooks()` - **Inner join query** to get authors with books
  - `findAuthorsWithBookCount()` - Get book count per author

**BookRepository.java:**
- Extends `JpaRepository<Book, Long>`
- Custom query methods:
  - `findByIsbn()` - Find book by ISBN
  - `findByGenre()` - Filter by genre
  - `findByAuthorId()` - Get books by author
  - `findBooksByAuthorIdUsingJoin()` - **Inner join** to fetch books with author
  - `findAllBooksWithAuthorDetails()` - **Inner join** for complete book-author info
  - `findBooksByGenreAndPriceRange()` - Complex filtering
  - `findBooksByAuthorNameContaining()` - Search books by author name

### 3. Service Layer

**AuthorService.java:**
- Business logic for author operations
- Exception handling for duplicate emails
- Transaction management with `@Transactional`
- Methods: create, read, update, delete, search

**BookService.java:**
- Business logic for book operations
- ISBN uniqueness validation
- Transaction management
- Methods: create, read, update, delete, search, filter by genre/author

### 4. Controller Layer

**AuthorController.java:**
- Spring MVC `@Controller` with request mappings
- Handles GET and POST requests
- Form validation with `@Valid` and `BindingResult`
- Flash attributes for success/error messages
- Methods:
  - `listAuthors()` - Display all authors
  - `showCreateForm()` - Show create form
  - `createAuthor()` - Handle create submission
  - `showEditForm()` - Show edit form
  - `updateAuthor()` - Handle update submission
  - `viewAuthor()` - Display author details
  - `deleteAuthor()` - Delete author
  - `searchAuthors()` - Search functionality
  - `listAuthorsWithBooks()` - Inner join result display

**BookController.java:**
- Similar structure to AuthorController
- Additional dropdown selection for author assignment
- Genre filtering and price range filtering

### 5. View Layer (JSP)

**Features:**
- Responsive design with custom CSS
- Gradient backgrounds and modern styling
- Form validation and error display
- Search functionality
- Success/error message alerts
- Table-based data display with action buttons
- Navigation menu across all pages

**Pages:**
- `home.jsp` - Landing page with application overview
- Author pages: list, create, edit, view
- Book pages: list, create, edit, view

### 6. Data Initialization

**DataInitializer.java:**
- Implements `CommandLineRunner`
- Populates database on application startup
- Creates 10 authors with diverse backgrounds
- Creates 20 books (2 per author) with realistic data
- Includes famous authors like J.K. Rowling, Stephen King, etc.

### 7. Testing

**Repository Tests:**
- `@DataJpaTest` for repository layer testing
- Tests for CRUD operations
- Tests for custom query methods
- Tests for inner join queries
- Uses `TestEntityManager` for data setup

**Service Tests:**
- `@ExtendWith(MockitoExtension.class)` for mocking
- Tests business logic with mocked repositories
- Tests exception handling
- Tests validation logic
- Achieves high code coverage

## Custom Query Methods (Inner Joins)

### 1. Authors with Books (Inner Join)
```java
@Query("SELECT a FROM Author a JOIN a.books b GROUP BY a.id HAVING COUNT(b) > 0")
List<Author> findAuthorsWithBooks();
```

### 2. Books by Author ID (Inner Join)
```java
@Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.id = :authorId")
List<Book> findBooksByAuthorIdUsingJoin(@Param("authorId") Long authorId);
```

### 3. All Books with Author Details (Inner Join)
```java
@Query("SELECT b.id, b.title, b.isbn, b.price, b.genre, a.name, a.email " +
       "FROM Book b INNER JOIN b.author a")
List<Object[]> findAllBooksWithAuthorDetails();
```

## Exception Handling

- **Data Integrity:** Prevents duplicate emails and ISBNs
- **Validation:** Uses Bean Validation (@Valid) for form inputs
- **Not Found:** Throws IllegalArgumentException for missing entities
- **User Feedback:** Flash messages for success/error states

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Steps to Run

1. **Clone or download the project**

2. **Navigate to project directory:**
   ```bash
   cd demo
   ```

3. **Build the project:**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Access the application:**
   - Web Interface: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:bookdb`
     - Username: `sa`
     - Password: (leave empty)

### Running Tests

```bash
./mvnw test
```

## Application URLs

- **Home Page:** http://localhost:8080/
- **Authors List:** http://localhost:8080/authors
- **Create Author:** http://localhost:8080/authors/new
- **Books List:** http://localhost:8080/books
- **Create Book:** http://localhost:8080/books/new
- **Authors with Books (Inner Join):** http://localhost:8080/authors/with-books

## Key Features Demonstrated

### ✅ Entity Relationships
- One-to-Many relationship between Author and Book
- Proper JPA annotations and cascade operations
- Bidirectional relationship management

### ✅ CRUD Operations
- **Create:** Forms with validation for adding authors and books
- **Read:** List views, detail views, and search functionality
- **Update:** Edit forms with pre-populated data
- **Delete:** Delete operations with confirmation

### ✅ Custom Query Methods
- Multiple custom queries using JPQL
- Inner join queries between entities
- Complex filtering and searching

### ✅ Service Layer
- Business logic separation
- Transaction management
- Exception handling
- Data validation

### ✅ Controller Layer
- Request mapping and routing
- Form handling and validation
- Model binding
- Flash attributes for messages

### ✅ View Layer
- JSP with JSTL
- Responsive CSS design
- Form validation feedback
- User-friendly interface

### ✅ Testing
- Repository layer tests
- Service layer tests with Mockito
- High test coverage
- Integration and unit tests

## Challenges Faced and Solutions

### Challenge 1: JSP Configuration
**Problem:** JSP pages not rendering, showing as download files.

**Solution:** 
- Added Tomcat Jasper dependency
- Configured view resolver in application.properties
- Created proper directory structure in webapp/WEB-INF/jsp/

### Challenge 2: Circular Reference in JSON
**Problem:** Infinite recursion when serializing entities with bidirectional relationships.

**Solution:**
- Used Lazy fetching strategy
- Avoided direct JSON serialization of entities
- Used DTOs when needed for API responses

### Challenge 3: Form Validation
**Problem:** Validation errors not displaying properly in JSP.

**Solution:**
- Used Spring Form tags (`<form:form>`)
- Added `BindingResult` parameter in controllers
- Used `<form:errors>` tag to display validation messages

### Challenge 4: Data Initialization
**Problem:** Duplicate data on application restart.

**Solution:**
- Added check in DataInitializer to verify if data exists
- Used H2 in-memory database that clears on restart
- Added conditional data population

### Challenge 5: Inner Join Queries
**Problem:** Writing efficient JPQL queries for inner joins.

**Solution:**
- Used entity associations in JPQL
- Leveraged JPA relationship mappings
- Created multiple query variations for different use cases

## Database Schema

```sql
-- Authors Table
CREATE TABLE authors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    country VARCHAR(100),
    biography VARCHAR(500)
);

-- Books Table
CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    isbn VARCHAR(255) NOT NULL UNIQUE,
    price DOUBLE NOT NULL,
    genre VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    author_id BIGINT NOT NULL,
    FOREIGN KEY (author_id) REFERENCES authors(id)
);
```

## Sample Data

The application comes pre-populated with:
- **10 Authors:** Including J.K. Rowling, George R.R. Martin, Stephen King, etc.
- **20 Books:** Two books per author, including popular titles like Harry Potter series, Game of Thrones, The Shining, etc.

## Testing Coverage

- **Repository Tests:** 18+ test cases
- **Service Tests:** 20+ test cases
- **Total Coverage:** High coverage of business logic and data access layers

## Future Enhancements

- Add pagination for large datasets
- Implement RESTful API endpoints
- Add user authentication and authorization
- Implement book ratings and reviews
- Add image upload for book covers
- Export data to PDF/Excel
- Advanced search with multiple filters
- Dashboard with statistics and charts

## Conclusion

This project successfully demonstrates:
- Clean architecture with proper layer separation
- Entity relationships with JPA annotations
- Custom query methods including inner joins
- Complete CRUD operations
- Professional UI with JSP and CSS
- Comprehensive testing strategy
- Exception handling and data validation
- Best practices in Spring Boot development

The application is fully functional, well-tested, and ready for demonstration.

## Author

This project was created as a Spring Boot learning project demonstrating enterprise-level application development practices.

## License

This project is created for educational purposes.

---

**Last Updated:** November 19, 2025

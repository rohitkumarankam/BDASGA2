# Book Management System - Setup and Running Guide

## Prerequisites

Before running this application, you need to have Java 17 or higher installed on your system.

### Installing Java on macOS

1. **Using Homebrew (Recommended):**
   ```bash
   # Install Homebrew if not already installed
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   
   # Install Java 17
   brew install openjdk@17
   
   # Link Java
   sudo ln -sfn /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk /Library/Java/JavaVirtualMachines/openjdk-17.jdk
   
   # Add to PATH (add to ~/.zshrc or ~/.bash_profile)
   echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
   source ~/.zshrc
   ```

2. **Using Oracle JDK:**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Install the .dmg file
   - Verify installation: `java -version`

3. **Using SDKMAN (Alternative):**
   ```bash
   # Install SDKMAN
   curl -s "https://get.sdkman.io" | bash
   source "$HOME/.sdkman/bin/sdkman-init.sh"
   
   # Install Java 17
   sdk install java 17.0.9-tem
   ```

### Verify Java Installation
```bash
java -version
# Should show: openjdk version "17.x.x" or similar
```

## Running the Application

### Option 1: Using Maven Wrapper (Recommended)

1. **Navigate to project directory:**
   ```bash
   cd /Users/rohith/Downloads/demo
   ```

2. **Make Maven wrapper executable (if needed):**
   ```bash
   chmod +x mvnw
   ```

3. **Clean and build the project:**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```

5. **Access the application:**
   - Open browser: http://localhost:8080

### Option 2: Using Maven (if installed)

```bash
mvn clean install
mvn spring-boot:run
```

### Option 3: Running JAR file

```bash
# Build the JAR
./mvnw clean package

# Run the JAR
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Running Tests Only

To run only the tests without starting the application:

```bash
./mvnw test
```

To run tests with detailed output:

```bash
./mvnw test -X
```

## Accessing Different Parts of the Application

Once the application is running, you can access:

1. **Home Page:**
   - URL: http://localhost:8080
   - Description: Landing page with application overview

2. **Authors Management:**
   - List: http://localhost:8080/authors
   - Create: http://localhost:8080/authors/new
   - Search: http://localhost:8080/authors/search?name=Stephen
   - Authors with Books (Inner Join): http://localhost:8080/authors/with-books

3. **Books Management:**
   - List: http://localhost:8080/books
   - Create: http://localhost:8080/books/new
   - Search: http://localhost:8080/books/search?title=Harry
   - By Genre: http://localhost:8080/books/genre/Fiction

4. **H2 Database Console:**
   - URL: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:bookdb`
   - Username: `sa`
   - Password: (leave empty)
   - Click "Connect"

## Testing the Application

### 1. View Pre-populated Data
- The application comes with 10 authors and 20 books pre-loaded
- Navigate to http://localhost:8080/authors to see all authors
- Navigate to http://localhost:8080/books to see all books

### 2. Test Create Operation
- Click "Add New Author" or "Add New Book"
- Fill in the form with valid data
- Submit and verify success message
- Check that data appears in the list

### 3. Test Read Operation
- Click "View" button on any author or book
- Verify all details are displayed correctly
- For authors, check that their books are listed

### 4. Test Update Operation
- Click "Edit" button on any author or book
- Modify some fields
- Submit and verify success message
- Check that changes are reflected

### 5. Test Search Functionality
- Use the search box on authors/books list page
- Enter a search term
- Verify filtered results

### 6. Test Inner Join Queries
- Visit: http://localhost:8080/authors/with-books
- This shows only authors who have books (inner join result)
- Click "Books" button next to any author to see their books using inner join

### 7. Test Validation
- Try to create an author with:
  - Duplicate email (should fail)
  - Invalid email format (should fail)
  - Empty required fields (should fail)
- Try to create a book with:
  - Duplicate ISBN (should fail)
  - Negative price (should fail)

## Application Features to Demonstrate

### 1. Entity Relationships
- Each book is associated with an author
- Authors can have multiple books
- Navigate between related entities

### 2. CRUD Operations
- **Create:** Use forms to add new authors and books
- **Read:** View lists and detail pages
- **Update:** Edit existing records
- **Delete:** Remove records (with confirmation)

### 3. Custom Queries
- Search by name (authors)
- Search by title (books)
- Filter by genre (books)
- Filter by country (authors)
- Inner join queries showing relationships

### 4. Exception Handling
- Try duplicate emails/ISBNs
- Try invalid data formats
- Observe error messages

### 5. UI/UX Features
- Responsive design
- Success/error messages
- Search functionality
- Navigation menu
- Modern styling

## Troubleshooting

### Problem: Port 8080 already in use
**Solution:**
```bash
# Find process using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>

# Or change port in application.properties
server.port=8081
```

### Problem: Maven build fails
**Solution:**
```bash
# Clear Maven cache
rm -rf ~/.m2/repository

# Rebuild
./mvnw clean install -U
```

### Problem: JSP pages not rendering
**Solution:**
- Ensure you're accessing via browser, not curl
- Check that webapp/WEB-INF/jsp/ directory exists
- Verify Tomcat Jasper dependency in pom.xml

### Problem: Database not populated
**Solution:**
- Check console logs for errors
- Delete target/ directory and rebuild
- Verify DataInitializer.java is being executed

### Problem: Tests fail
**Solution:**
```bash
# Run tests with detailed output
./mvnw test -X

# Run specific test class
./mvnw test -Dtest=AuthorServiceTest

# Skip tests during build
./mvnw clean install -DskipTests
```

## Stopping the Application

To stop the running application:
- Press `Ctrl + C` in the terminal where the application is running

## Project Structure Quick Reference

```
demo/
├── src/main/java/          # Java source code
│   ├── config/             # Configuration classes
│   ├── controller/         # MVC controllers
│   ├── entity/             # JPA entities
│   ├── repository/         # Data access layer
│   └── service/            # Business logic
├── src/main/resources/     # Resources
│   ├── application.properties  # Configuration
│   └── static/css/         # CSS files
├── src/main/webapp/        # Web resources
│   └── WEB-INF/jsp/        # JSP view files
├── src/test/java/          # Test cases
├── pom.xml                 # Maven dependencies
└── README.md               # Documentation
```

## Key URLs Summary

| Feature | URL |
|---------|-----|
| Home | http://localhost:8080 |
| Authors List | http://localhost:8080/authors |
| Create Author | http://localhost:8080/authors/new |
| Books List | http://localhost:8080/books |
| Create Book | http://localhost:8080/books/new |
| Authors with Books (Join) | http://localhost:8080/authors/with-books |
| H2 Console | http://localhost:8080/h2-console |

## Sample Credentials (H2 Console)

- **JDBC URL:** `jdbc:h2:mem:bookdb`
- **Username:** `sa`
- **Password:** (empty)

## Next Steps

1. Install Java 17 using one of the methods above
2. Navigate to project directory
3. Run `./mvnw spring-boot:run`
4. Open http://localhost:8080 in your browser
5. Explore the application features
6. Review README.md for detailed documentation

## Support

For any issues or questions:
1. Check the troubleshooting section
2. Review console logs for error messages
3. Verify all prerequisites are installed
4. Check that port 8080 is available

---

**Note:** This application uses an in-memory H2 database. All data is lost when the application stops. For persistent storage, you can configure MySQL or PostgreSQL in application.properties.

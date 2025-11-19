<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Manage your authors and books efficiently</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
            <a href="${pageContext.request.contextPath}/authors/with-books">Authors with Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Welcome to Book Management System</h2>
            </div>

            <div class="card">
                <h2>About This Application</h2>
                <p>This is a comprehensive Spring Boot application for managing books and authors. The system provides:</p>
                <ul style="margin-top: 15px; line-height: 2;">
                    <li><strong>Author Management:</strong> Create, read, update, and delete author information</li>
                    <li><strong>Book Management:</strong> Manage book details including title, ISBN, price, and genre</li>
                    <li><strong>Relationship Tracking:</strong> Track which books belong to which authors</li>
                    <li><strong>Search Functionality:</strong> Find authors and books easily</li>
                    <li><strong>Data Validation:</strong> Ensure data integrity with proper validation</li>
                </ul>
            </div>

            <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 20px; margin-top: 30px;">
                <div class="card" style="text-align: center;">
                    <h2>👤 Authors</h2>
                    <p style="margin: 15px 0;">Manage author information including name, email, country, and biography.</p>
                    <a href="${pageContext.request.contextPath}/authors" class="btn btn-primary">View Authors</a>
                </div>

                <div class="card" style="text-align: center;">
                    <h2>📖 Books</h2>
                    <p style="margin: 15px 0;">Manage book details including title, ISBN, price, genre, and description.</p>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">View Books</a>
                </div>
            </div>

            <div class="card" style="margin-top: 30px;">
                <h2>Features Implemented</h2>
                <ul style="margin-top: 15px; line-height: 2;">
                    <li>✅ Entity classes with JPA annotations and relationships (One-to-Many)</li>
                    <li>✅ Repository layer with custom query methods including inner joins</li>
                    <li>✅ Service layer with business logic and exception handling</li>
                    <li>✅ Controller layer with CRUD operations</li>
                    <li>✅ JSP views with CSS styling for user-friendly interface</li>
                    <li>✅ Form validation and error handling</li>
                    <li>✅ Database populated with sample data</li>
                    <li>✅ Unit tests for repository and service layers</li>
                </ul>
            </div>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Book Details</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Book Details</h2>
                <div>
                    <a href="${pageContext.request.contextPath}/books/edit/${book.id}" 
                       class="btn btn-warning">Edit</a>
                    <a href="${pageContext.request.contextPath}/books" 
                       class="btn btn-secondary">Back to List</a>
                </div>
            </div>

            <div class="card">
                <h2>Book Information</h2>
                <div class="card-detail">
                    <strong>ID:</strong> ${book.id}
                </div>
                <div class="card-detail">
                    <strong>Title:</strong> ${book.title}
                </div>
                <div class="card-detail">
                    <strong>ISBN:</strong> ${book.isbn}
                </div>
                <div class="card-detail">
                    <strong>Genre:</strong> ${book.genre}
                </div>
                <div class="card-detail">
                    <strong>Price:</strong> $${book.price}
                </div>
                <div class="card-detail">
                    <strong>Description:</strong><br>
                    <p style="margin-top: 10px; line-height: 1.6;">
                        ${not empty book.description ? book.description : 'No description available'}
                    </p>
                </div>
            </div>

            <div class="card">
                <h2>Author Information</h2>
                <div class="card-detail">
                    <strong>Name:</strong> 
                    <a href="${pageContext.request.contextPath}/authors/${book.author.id}">
                        ${book.author.name}
                    </a>
                </div>
                <div class="card-detail">
                    <strong>Email:</strong> ${book.author.email}
                </div>
                <div class="card-detail">
                    <strong>Country:</strong> ${book.author.country}
                </div>
                <div style="margin-top: 20px;">
                    <a href="${pageContext.request.contextPath}/authors/${book.author.id}" 
                       class="btn btn-primary">View Author Details</a>
                    <a href="${pageContext.request.contextPath}/books/author/${book.author.id}" 
                       class="btn btn-secondary">View All Books by This Author</a>
                </div>
            </div>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

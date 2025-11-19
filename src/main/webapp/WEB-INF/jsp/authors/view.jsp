<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Author Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Author Details</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Author Details</h2>
                <div>
                    <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" 
                       class="btn btn-warning">Edit</a>
                    <a href="${pageContext.request.contextPath}/authors" 
                       class="btn btn-secondary">Back to List</a>
                </div>
            </div>

            <div class="card">
                <h2>Author Information</h2>
                <div class="card-detail">
                    <strong>ID:</strong> ${author.id}
                </div>
                <div class="card-detail">
                    <strong>Name:</strong> ${author.name}
                </div>
                <div class="card-detail">
                    <strong>Email:</strong> ${author.email}
                </div>
                <div class="card-detail">
                    <strong>Country:</strong> ${author.country}
                </div>
                <div class="card-detail">
                    <strong>Biography:</strong><br>
                    <p style="margin-top: 10px; line-height: 1.6;">
                        ${not empty author.biography ? author.biography : 'No biography available'}
                    </p>
                </div>
            </div>

            <div class="card">
                <h2>Books by ${author.name} (${author.books.size()} books)</h2>
                <c:choose>
                    <c:when test="${empty author.books}">
                        <p style="color: #718096;">This author has not published any books yet.</p>
                        <a href="${pageContext.request.contextPath}/books/new" 
                           class="btn btn-success" style="margin-top: 15px;">Add Book</a>
                    </c:when>
                    <c:otherwise>
                        <div class="table-container">
                            <table>
                                <thead>
                                    <tr>
                                        <th>Title</th>
                                        <th>ISBN</th>
                                        <th>Genre</th>
                                        <th>Price</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="book" items="${author.books}">
                                        <tr>
                                            <td><strong>${book.title}</strong></td>
                                            <td>${book.isbn}</td>
                                            <td>${book.genre}</td>
                                            <td>$${book.price}</td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/books/${book.id}" 
                                                   class="btn btn-primary">View</a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

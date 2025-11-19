<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Books Management</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
            <a href="${pageContext.request.contextPath}/authors/with-books">Authors with Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>All Books</h2>
                <a href="${pageContext.request.contextPath}/books/new" class="btn btn-success">+ Add New Book</a>
            </div>

            <c:if test="${not empty successMessage}">
                <div class="alert alert-success">${successMessage}</div>
            </c:if>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-error">${errorMessage}</div>
            </c:if>

            <c:if test="${not empty selectedAuthor}">
                <div class="alert alert-success">
                    Showing books by author: <strong>${selectedAuthor.name}</strong> (Inner Join Query Result)
                </div>
            </c:if>

            <c:if test="${not empty selectedGenre}">
                <div class="alert alert-success">
                    Showing books in genre: <strong>${selectedGenre}</strong>
                </div>
            </c:if>

            <form action="${pageContext.request.contextPath}/books/search" method="get" class="search-form">
                <input type="text" name="title" placeholder="Search books by title..." 
                       value="${searchTitle}" class="form-control">
                <button type="submit" class="btn btn-primary">Search</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Clear</a>
            </form>

            <c:choose>
                <c:when test="${empty books}">
                    <div class="empty-state">
                        <h3>No Books Found</h3>
                        <p>Start by adding your first book!</p>
                        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">Add Book</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Title</th>
                                    <th>ISBN</th>
                                    <th>Author</th>
                                    <th>Genre</th>
                                    <th>Price</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="book" items="${books}">
                                    <tr>
                                        <td>${book.id}</td>
                                        <td><strong>${book.title}</strong></td>
                                        <td>${book.isbn}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/authors/${book.author.id}">
                                                ${book.author.name}
                                            </a>
                                        </td>
                                        <td>${book.genre}</td>
                                        <td>$${book.price}</td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="${pageContext.request.contextPath}/books/${book.id}" 
                                                   class="btn btn-primary">View</a>
                                                <a href="${pageContext.request.contextPath}/books/edit/${book.id}" 
                                                   class="btn btn-warning">Edit</a>
                                                <form action="${pageContext.request.contextPath}/books/delete/${book.id}" 
                                                      method="post" style="display: inline;"
                                                      onsubmit="return confirm('Are you sure you want to delete this book?');">
                                                    <button type="submit" class="btn btn-danger">Delete</button>
                                                </form>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <p style="margin-top: 20px; color: #718096;">Total Books: ${books.size()}</p>
                </c:otherwise>
            </c:choose>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

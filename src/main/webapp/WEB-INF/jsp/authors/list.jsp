<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Authors List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Authors Management</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
            <a href="${pageContext.request.contextPath}/authors/with-books">Authors with Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>All Authors</h2>
                <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-success">+ Add New Author</a>
            </div>

            <c:if test="${not empty successMessage}">
                <div class="alert alert-success">${successMessage}</div>
            </c:if>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-error">${errorMessage}</div>
            </c:if>

            <form action="${pageContext.request.contextPath}/authors/search" method="get" class="search-form">
                <input type="text" name="name" placeholder="Search authors by name..." 
                       value="${searchName}" class="form-control">
                <button type="submit" class="btn btn-primary">Search</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Clear</a>
            </form>

            <c:if test="${withBooksOnly}">
                <div class="alert alert-success">
                    Showing only authors who have published books (Inner Join Query Result)
                </div>
            </c:if>

            <c:choose>
                <c:when test="${empty authors}">
                    <div class="empty-state">
                        <h3>No Authors Found</h3>
                        <p>Start by adding your first author!</p>
                        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">Add Author</a>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Email</th>
                                    <th>Country</th>
                                    <th>Books Count</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="author" items="${authors}">
                                    <tr>
                                        <td>${author.id}</td>
                                        <td><strong>${author.name}</strong></td>
                                        <td>${author.email}</td>
                                        <td>${author.country}</td>
                                        <td>${author.books.size()}</td>
                                        <td>
                                            <div class="action-buttons">
                                                <a href="${pageContext.request.contextPath}/authors/${author.id}" 
                                                   class="btn btn-primary">View</a>
                                                <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" 
                                                   class="btn btn-warning">Edit</a>
                                                <a href="${pageContext.request.contextPath}/books/author/${author.id}" 
                                                   class="btn btn-secondary">Books</a>
                                                <form action="${pageContext.request.contextPath}/authors/delete/${author.id}" 
                                                      method="post" style="display: inline;"
                                                      onsubmit="return confirm('Are you sure you want to delete this author?');">
                                                    <button type="submit" class="btn btn-danger">Delete</button>
                                                </form>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <p style="margin-top: 20px; color: #718096;">Total Authors: ${authors.size()}</p>
                </c:otherwise>
            </c:choose>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

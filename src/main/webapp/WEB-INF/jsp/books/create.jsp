<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Book</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Create New Book</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Add New Book</h2>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Back to List</a>
            </div>

            <div class="card">
                <form:form action="${pageContext.request.contextPath}/books" 
                          method="post" modelAttribute="book">
                    <div class="form-group">
                        <label for="title">Title *</label>
                        <form:input path="title" id="title" class="form-control" 
                                   placeholder="Enter book title" required="required"/>
                        <form:errors path="title" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="isbn">ISBN *</label>
                        <form:input path="isbn" id="isbn" class="form-control" 
                                   placeholder="Enter ISBN (e.g., 978-0-123456-78-9)" required="required"/>
                        <form:errors path="isbn" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="authorId">Author *</label>
                        <select name="authorId" id="authorId" class="form-control" required>
                            <option value="">-- Select Author --</option>
                            <c:forEach var="author" items="${authors}">
                                <option value="${author.id}">${author.name} (${author.email})</option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="genre">Genre *</label>
                        <form:select path="genre" id="genre" class="form-control" required="required">
                            <option value="">-- Select Genre --</option>
                            <option value="Fiction">Fiction</option>
                            <option value="Non-Fiction">Non-Fiction</option>
                            <option value="Science Fiction">Science Fiction</option>
                            <option value="Fantasy">Fantasy</option>
                            <option value="Mystery">Mystery</option>
                            <option value="Thriller">Thriller</option>
                            <option value="Romance">Romance</option>
                            <option value="Horror">Horror</option>
                            <option value="Biography">Biography</option>
                            <option value="History">History</option>
                            <option value="Self-Help">Self-Help</option>
                            <option value="Technology">Technology</option>
                        </form:select>
                        <form:errors path="genre" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="price">Price ($) *</label>
                        <form:input path="price" type="number" step="0.01" min="0" 
                                   id="price" class="form-control" placeholder="Enter price" required="required"/>
                        <form:errors path="price" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="description">Description</label>
                        <form:textarea path="description" id="description" class="form-control" 
                                      placeholder="Enter book description" rows="5"/>
                        <form:errors path="description" cssClass="error-message"/>
                    </div>

                    <div style="display: flex; gap: 10px;">
                        <button type="submit" class="btn btn-success">Create Book</button>
                        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>

        <footer>
            <p>&copy; 2025 Book Management System. Built with Spring Boot.</p>
        </footer>
    </div>
</body>
</html>

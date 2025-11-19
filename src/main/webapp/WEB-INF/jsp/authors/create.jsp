<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Author</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p>Create New Author</p>
        </header>

        <nav>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/authors">Authors</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Add New Author</h2>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Back to List</a>
            </div>

            <div class="card">
                <form:form action="${pageContext.request.contextPath}/authors" 
                          method="post" modelAttribute="author">
                    <div class="form-group">
                        <label for="name">Name *</label>
                        <form:input path="name" id="name" class="form-control" 
                                   placeholder="Enter author name" required="required"/>
                        <form:errors path="name" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="email">Email *</label>
                        <form:input path="email" type="email" id="email" 
                                   class="form-control" placeholder="Enter email address" required="required"/>
                        <form:errors path="email" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="country">Country</label>
                        <form:input path="country" id="country" class="form-control" 
                                   placeholder="Enter country"/>
                        <form:errors path="country" cssClass="error-message"/>
                    </div>

                    <div class="form-group">
                        <label for="biography">Biography</label>
                        <form:textarea path="biography" id="biography" class="form-control" 
                                      placeholder="Enter author biography" rows="5"/>
                        <form:errors path="biography" cssClass="error-message"/>
                    </div>

                    <div style="display: flex; gap: 10px;">
                        <button type="submit" class="btn btn-success">Create Author</button>
                        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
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

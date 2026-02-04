<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Admin Dashboard</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
  <jsp:include page="/WEB-INF/includes/header.jsp"/>
  <div class="container mt-5">
    <h2>Admin Dashboard</h2>
    <div class="row g-4 mt-4">
      <div class="col-md-4">
        <div class="card text-center p-4 border-primary">
          <h5>Total Categories</h5>
          <h3>${totalCategories}</h3>
          <a href="categories" class="btn btn-outline-primary">Manage Categories</a>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card text-center p-4 border-success">
          <h5>Total Users</h5>
          <h3>${totalUsers}</h3>
          <a href="users" class="btn btn-outline-success">Manage Users</a>
        </div>
      </div>
    </div>
  </div>
  <jsp:include page="/WEB-INF/includes/footer.jsp"/>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
